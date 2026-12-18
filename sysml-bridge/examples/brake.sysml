package BrakeSystem {
    private import ScalarValues::*;
    private import Palladio::*;

    // Draft from the concept phase, agreed with the chassis team.

    requirement def BrakeLatency {
        doc /* The brake command must arrive within 20 ms. */
        attribute maxMs : Real = 20.0;
    }

    port def IObstacles :> OperationInterface {
        action publishObstacles;
    }

    port def IBrakeCmd :> OperationInterface {
        action sendBrakeCmd;   // sent every 10 ms
        action release;
    }

    part def Perception :> BasicComponent {
        doc /* Fuses radar and camera. */
        port obstacles : IObstacles;
    }

    part def BrakeControl :> BasicComponent {
        attribute gain : Real = 0.8;
        port obstacles : ~IObstacles;
        port brake : IBrakeCmd;

        state modes {
            entry; then idle;
            state idle;
            state braking;
        }
    }

    part vehicle {
        part perception : Perception;
        part control : BrakeControl;
        interface perception.obstacles to control.obstacles;
        satisfy requirement latency : BrakeLatency by control;
    }
}
