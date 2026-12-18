package VehicleSystem {
    private import ScalarValues::*;
    private import Palladio::*;
    private import KAMP4AS::*;

    // Braking and steering by a central ADAS computer, plus a small body domain.
    // sysml-bridge keeps software, system, hardware and deployment in sync with Palladio and KAMP4AS.
    // Requirements, states and comments exist only here and stay untouched.

    requirement def BrakeLatency {
        doc /* A detected obstacle must reach the brake actuator within this time. */
        attribute maxMs : Real = 50.0;
    }

    // ------------------------------------------------------------------ Software (Palladio repository)

    attribute def Obstacle :> CompositeDataType {
        attribute distanceM : Real;
        attribute relativeSpeed : Real;
    }
    attribute def ObstacleList :> CollectionDataType { attribute :>> elements : Obstacle; }

    port def IObstacles :> OperationInterface {
        action publishObstacles { in obstacles : ObstacleList; }
    }
    port def IBrakeCmd :> OperationInterface {
        action sendBrakeCmd { in deceleration : Real; out result : Boolean; }
    }
    port def ISteerCmd :> OperationInterface {
        action sendSteerCmd { in angle : Real; }
    }
    port def IDoorStatus :> OperationInterface {
        action publishDoorStatus { in locked : Boolean; }
    }

    part def PerceptionSW :> BasicComponent {
        doc /* Fuses radar and camera. */
        port obstacles : IObstacles;
    }
    part def BrakeSW :> BasicComponent {
        port brake : IBrakeCmd;
        port obstacles : ~IObstacles;

        state modes {
            entry; then idle;
            state idle;
            state braking;
        }
    }
    part def SteeringSW :> BasicComponent {
        port steer : ISteerCmd;
        port obstacles : ~IObstacles;
    }
    part def BodySW :> BasicComponent {
        port doors : IDoorStatus;
    }
    part def GatewaySW :> BasicComponent {
        port brake : ~IBrakeCmd;
        port steer : ~ISteerCmd;
        port doors : ~IDoorStatus;
    }

    // ---------------------------------------------------------------------- Instances (Palladio system)

    part software : System {
        part perception : PerceptionSW;
        part brakes : BrakeSW;
        part steering : SteeringSW;
        part body : BodySW;
        part central : GatewaySW;

        interface brakes.obstacles to perception.obstacles;
        interface steering.obstacles to perception.obstacles;
        interface central.brake to brakes.brake;
        interface central.steer to steering.steer;
        interface central.doors to body.doors;
    }

    // ------------------------------------------------------------------------------ Hardware (KAMP4AS)

    part def ChassisEcu :> ECU {
        doc /* Common platform of the chassis domain. */
        attribute :>> cpuCapacity = 100.0;
        attribute :>> memoryCapacity = 256.0;
        attribute :>> powerConsumptionWatts = 15.0;
        attribute :>> asil = AsilLevel::D;
    }

    part hardware : EEArchitecture {
        part CAN_ADAS : CanFdBus { attribute :>> baudrate = 2000000; }
        part FlexRay_Safety : FlexRayBus { attribute :>> baudrate = 10000000; }
        part CAN_Chassis : CanBus { attribute :>> baudrate = 500000; }
        part LIN_Body : LinBus { attribute :>> baudrate = 19200; }

        part Sensor_Radar : Sensor {
            attribute :>> sensorType = "Radar";
            port radarCan : BusPort { ref :>> bus = CAN_ADAS; }
        }
        part Sensor_Camera : Sensor {
            attribute :>> sensorType = "Camera";
            port cameraCan : BusPort { ref :>> bus = CAN_ADAS; }
        }
        part DCU_ADAS : DCU {
            attribute :>> domain = "ADAS";
            attribute :>> asil = AsilLevel::D;
            attribute :>> powerConsumptionWatts = 45.0;
            port adasCan : BusPort { ref :>> bus = CAN_ADAS; }
            port adasFlexRay : BusPort { ref :>> bus = FlexRay_Safety; }
            port adasChassis : BusPort { ref :>> bus = CAN_Chassis; }
        }

        part chassis {   // only groups the parts, has no counterpart in KAMP4AS
            part ECU_Brake : ChassisEcu {
                port brakeFlexRay : BusPort { ref :>> bus = FlexRay_Safety; }
                port brakeCan : BusPort { ref :>> bus = CAN_Chassis; }
            }
            part ECU_Steering : ChassisEcu {
                port steeringFlexRay : BusPort { ref :>> bus = FlexRay_Safety; }
                port steeringCan : BusPort { ref :>> bus = CAN_Chassis; }
            }
            part Actuator_Brake : Actuator { port brakeActuatorCan : BusPort { ref :>> bus = CAN_Chassis; } }
            part Actuator_Steering : Actuator { port steeringActuatorCan : BusPort { ref :>> bus = CAN_Chassis; } }
        }

        part ECU_Body : ECU {
            port bodyLin : BusPort { ref :>> bus = LIN_Body; }
            port bodyCan : BusPort { ref :>> bus = CAN_Chassis; }
        }
        part Actuator_Door : Actuator { port doorLin : BusPort { ref :>> bus = LIN_Body; } }

        item RadarPerception : Signal {
            attribute :>> payloadBytes = 8;
            attribute :>> cycleTimeMs = 20;
            ref :>> carriedBy = CAN_ADAS;
            ref :>> senderPort = Sensor_Radar.radarCan;
            ref :>> receiverPorts = DCU_ADAS.adasCan;
        }
        item CameraPerception : Signal {
            attribute :>> payloadBytes = 16;
            attribute :>> cycleTimeMs = 33;
            ref :>> carriedBy = CAN_ADAS;
            ref :>> senderPort = Sensor_Camera.cameraCan;
            ref :>> receiverPorts = DCU_ADAS.adasCan;
        }
        item BrakeCommand : Signal {
            attribute :>> payloadBytes = 8;
            attribute :>> cycleTimeMs = 10;
            attribute :>> asil = AsilLevel::D;
            attribute :>> maxLatencyMs = 10;
            ref :>> carriedBy = FlexRay_Safety;
            ref :>> senderPort = DCU_ADAS.adasFlexRay;
            ref :>> receiverPorts = chassis.ECU_Brake.brakeFlexRay;
        }
        item SteerCommand : Signal {
            attribute :>> payloadBytes = 8;
            attribute :>> cycleTimeMs = 10;
            ref :>> carriedBy = FlexRay_Safety;
            ref :>> senderPort = DCU_ADAS.adasFlexRay;
            ref :>> receiverPorts = chassis.ECU_Steering.steeringFlexRay;
        }
        item BrakeActuate : Signal {
            attribute :>> payloadBytes = 4;
            attribute :>> cycleTimeMs = 10;
            ref :>> carriedBy = CAN_Chassis;
            ref :>> senderPort = chassis.ECU_Brake.brakeCan;
            ref :>> receiverPorts = chassis.Actuator_Brake.brakeActuatorCan;
        }
        item SteerActuate : Signal {
            attribute :>> payloadBytes = 4;
            attribute :>> cycleTimeMs = 10;
            ref :>> carriedBy = CAN_Chassis;
            ref :>> senderPort = chassis.ECU_Steering.steeringCan;
            ref :>> receiverPorts = chassis.Actuator_Steering.steeringActuatorCan;
        }
        item VehicleState : Signal {
            attribute :>> payloadBytes = 4;
            attribute :>> cycleTimeMs = 20;
            ref :>> carriedBy = CAN_Chassis;
            ref :>> senderPort = chassis.ECU_Brake.brakeCan;
            ref :>> receiverPorts = DCU_ADAS.adasChassis;
        }
        item DoorLock : Signal {
            attribute :>> payloadBytes = 2;
            attribute :>> cycleTimeMs = 100;
            ref :>> carriedBy = LIN_Body;
            ref :>> senderPort = ECU_Body.bodyLin;
            ref :>> receiverPorts = Actuator_Door.doorLin;
        }
        item BodyStatus : Signal {
            attribute :>> payloadBytes = 4;
            attribute :>> cycleTimeMs = 50;
            ref :>> carriedBy = CAN_Chassis;
            ref :>> senderPort = ECU_Body.bodyCan;
            ref :>> receiverPorts = DCU_ADAS.adasChassis;
        }
    }

    // ---------------------------------------------------------------------------- Deployment (KAMP4AS)

    part deployment : Deployment {
        allocate software.perception to hardware.DCU_ADAS;
        allocate software.central to hardware.DCU_ADAS;
        allocate software.brakes to hardware.chassis.ECU_Brake;
        allocate software.steering to hardware.chassis.ECU_Steering;
        allocate software.body to hardware.ECU_Body;

        allocate IBrakeCmd::sendBrakeCmd to hardware.BrakeCommand;
        allocate IDoorStatus::publishDoorStatus to hardware.DoorLock;
    }

    satisfy requirement latency : BrakeLatency by software.brakes;
}
