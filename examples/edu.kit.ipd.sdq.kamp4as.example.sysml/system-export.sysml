// KAMP4AS - SysML v2 Export (aus den KAMP-Modellen erzeugt, inkl. Deployment).
package VehicleSystem {

    // Knoten
    part Sensor_Radar : Sensor {
        attribute buses = CAN_ADAS;
    }
    part Sensor_Camera : Sensor {
        attribute buses = CAN_ADAS;
    }
    part DCU_ADAS : DCU {
        attribute buses = CAN_ADAS, FlexRay_Safety, CAN_Chassis;
    }
    part ECU_Brake : ECU {
        attribute buses = FlexRay_Safety, CAN_Chassis;
    }
    part ECU_Steering : ECU {
        attribute buses = FlexRay_Safety, CAN_Chassis;
    }
    part Actuator_Brake : Actuator {
        attribute buses = CAN_Chassis;
    }
    part Actuator_Steering : Actuator {
        attribute buses = CAN_Chassis;
    }
    part ECU_Body : ECU {
        attribute buses = LIN_Body, CAN_Chassis;
    }
    part Actuator_Door : Actuator {
        attribute buses = LIN_Body;
    }

    // Busse
    part CAN_ADAS : CanFdBus {
        attribute baudrate = 2000000;
    }
    part FlexRay_Safety : FlexRayBus {
        attribute baudrate = 10000000;
    }
    part CAN_Chassis : CanBus {
        attribute baudrate = 500000;
    }
    part LIN_Body : LinBus {
        attribute baudrate = 19200;
    }

    // Signale
    part RadarPerception : Signal {
        attribute payloadBytes = 8;
        attribute cycleTimeMs = 20;
        attribute carriedBy = CAN_ADAS;
        attribute sender = Sensor_Radar;
        attribute receivers = DCU_ADAS;
    }
    part CameraPerception : Signal {
        attribute payloadBytes = 16;
        attribute cycleTimeMs = 33;
        attribute carriedBy = CAN_ADAS;
        attribute sender = Sensor_Camera;
        attribute receivers = DCU_ADAS;
    }
    part BrakeCommand : Signal {
        attribute payloadBytes = 8;
        attribute cycleTimeMs = 10;
        attribute carriedBy = FlexRay_Safety;
        attribute sender = DCU_ADAS;
        attribute receivers = ECU_Brake;
    }
    part SteerCommand : Signal {
        attribute payloadBytes = 8;
        attribute cycleTimeMs = 10;
        attribute carriedBy = FlexRay_Safety;
        attribute sender = DCU_ADAS;
        attribute receivers = ECU_Steering;
    }
    part BrakeActuate : Signal {
        attribute payloadBytes = 4;
        attribute cycleTimeMs = 10;
        attribute carriedBy = CAN_Chassis;
        attribute sender = ECU_Brake;
        attribute receivers = Actuator_Brake;
    }
    part SteerActuate : Signal {
        attribute payloadBytes = 4;
        attribute cycleTimeMs = 10;
        attribute carriedBy = CAN_Chassis;
        attribute sender = ECU_Steering;
        attribute receivers = Actuator_Steering;
    }
    part VehicleState : Signal {
        attribute payloadBytes = 4;
        attribute cycleTimeMs = 20;
        attribute carriedBy = CAN_Chassis;
        attribute sender = ECU_Brake;
        attribute receivers = DCU_ADAS;
    }
    part DoorLock : Signal {
        attribute payloadBytes = 2;
        attribute cycleTimeMs = 100;
        attribute carriedBy = LIN_Body;
        attribute sender = ECU_Body;
        attribute receivers = Actuator_Door;
    }
    part BodyStatus : Signal {
        attribute payloadBytes = 4;
        attribute cycleTimeMs = 50;
        attribute carriedBy = CAN_Chassis;
        attribute sender = ECU_Body;
        attribute receivers = DCU_ADAS;
    }

    // Software
    part PerceptionSW : SwComponent {
        attribute provides = IObstacles;
    }
    part BrakeSW : SwComponent {
        attribute provides = IBrakeCmd;
        attribute requires = IObstacles;
    }
    part SteeringSW : SwComponent {
        attribute provides = ISteerCmd;
        attribute requires = IObstacles;
    }
    part BodySW : SwComponent {
        attribute provides = IDoorStatus;
    }
    part GatewaySW : SwComponent {
        attribute requires = IBrakeCmd, ISteerCmd, IDoorStatus;
    }
    part IObstacles : SwInterface {
        attribute signatures = publishObstacles;
    }
    part IBrakeCmd : SwInterface {
        attribute signatures = sendBrakeCmd;
    }
    part ISteerCmd : SwInterface {
        attribute signatures = sendSteerCmd;
    }
    part IDoorStatus : SwInterface {
        attribute signatures = publishDoorStatus;
    }

    // Deployment (SWC -> ECU)
    part A_PerceptionSW_DCU_ADAS : Allocation {
        attribute component = PerceptionSW;
        attribute host = DCU_ADAS;
    }
    part A_GatewaySW_DCU_ADAS : Allocation {
        attribute component = GatewaySW;
        attribute host = DCU_ADAS;
    }
    part A_BrakeSW_ECU_Brake : Allocation {
        attribute component = BrakeSW;
        attribute host = ECU_Brake;
    }

}
