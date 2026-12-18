library package KAMP4AS {
    doc /*
     * Vocabulary that sysml-bridge translates to the hardware and deployment models of KAMP4AS and
     * back. Types and features have the names of the metamodel (as.ecore). A feature that is not set
     * in a model has the default given here.
     */
    private import ScalarValues::*;

    part def EEArchitecture {
        doc /* Type of the part that holds the hardware. Becomes hardware.xmi. */
    }

    part def Deployment {
        doc /*
         * Type of the part that holds the deployment. Becomes deployment.xmi. Write
         *   allocate system.component to architecture.node;
         *   allocate Interface::signature to architecture.signal;
         *   allocate Interface::signature to architecture.service;
         */
    }

    // Nodes

    enum def AsilLevel { enum QM; enum A; enum B; enum C; enum D; }

    abstract part def HwNode {
        attribute asil : AsilLevel default AsilLevel::QM;
        attribute powerConsumptionWatts : Real default 0.0;
    }
    part def ECU :> HwNode {
        attribute cpuCapacity : Real default 0.0;
        attribute memoryCapacity : Real default 0.0;
    }
    part def DCU :> HwNode {
        attribute domain : String [0..1];
        ref part managedEcus : ECU [0..*];
    }
    part def Sensor :> HwNode {
        attribute sensorType : String [0..1];
        attribute dataRateBitsPerSecond : Real default 0.0;
    }
    part def Actuator :> HwNode {
        attribute actuatorType : String [0..1];
    }
    port def BusPort {
        doc /* Type of the ports of a node. One port for each bus that the node is attached to. */
        ref part bus : Bus [0..1];
    }

    // Buses and gateways

    abstract part def Bus {
        attribute baudrate : Real default 0.0;
        attribute currentBusLoad : Real default 0.0;
        attribute maxBusLoad : Real default 0.8;
        ref part attachedNodes : HwNode [0..*] {
            doc /* Only needed if it differs from the nodes whose ports refer to this bus. */
        }
        attribute securityZone : String [0..1];
    }
    part def CanBus :> Bus;
    part def CanFdBus :> Bus;
    part def FlexRayBus :> Bus;
    part def LinBus :> Bus;
    part def AutomotiveEthernetBus :> Bus;

    part def Gateway {
        ref part connectedBuses : Bus [0..*];
        attribute forwardingLatencyMs : Real default 0.0;
    }
    part def SignalPath {
        doc /* A route, part of its gateway. */
        ref part hops : Bus [0..*] ordered;
        ref part gateways : Gateway [0..*] ordered;
    }

    // Signals

    enum def CalLevel { enum QM; enum CAL1; enum CAL2; enum CAL3; enum CAL4; }

    item def Signal {
        attribute payloadBytes : Integer default 0;
        attribute cycleTimeMs : Real default 0.0;
        attribute asil : AsilLevel default AsilLevel::QM;
        attribute cal : CalLevel default CalLevel::QM;
        attribute authentic : Boolean default false;
        attribute confidential : Boolean default false;
        attribute maxLatencyMs : Real default 0.0;
        ref part carriedBy : Bus [0..1];
        ref port senderPort : BusPort [0..1];
        ref port receiverPorts : BusPort [0..*];
        ref part path : SignalPath [0..1];
    }

    // Wiring harness and power supply

    part def HarnessSegment {
        attribute connector : String [0..1];
        ref port connects : BusPort [0..*];
    }
    part def PowerRail {
        attribute voltage : Real default 12.0;
        attribute maxPowerWatts : Real default 0.0;
        attribute fuseRatingAmps : Real default 0.0;
        ref part suppliedNodes : HwNode [0..*];
    }

    // Service-oriented communication

    enum def ServiceOperationKind { enum METHOD; enum EVENT; enum FIELD; }
    enum def ServiceBinding { enum SOME_IP; enum DDS; }

    part def ServiceInterface {
        attribute serviceId : Integer default 0;
        attribute majorVersion : Integer default 0;
        attribute minorVersion : Integer default 0;
    }
    part def ServiceOperation {
        doc /* Part of its service interface. */
        attribute kind : ServiceOperationKind default ServiceOperationKind::METHOD;
    }
    part def ServiceInstance {
        ref part service : ServiceInterface [0..1];
        ref part provider : HwNode [0..1];
        ref part consumers : HwNode [0..*];
        ref part boundTo : Bus [0..1];
        attribute 'binding' : ServiceBinding default ServiceBinding::SOME_IP;
    }
}
