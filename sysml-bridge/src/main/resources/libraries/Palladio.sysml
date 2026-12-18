library package Palladio {
    doc /* Vocabulary that sysml-bridge translates to the Palladio Component Model (PCM) and back. */
    private import ScalarValues::*;

    // Repository

    part def BasicComponent {
        doc /* Specialize it for every software component. Becomes a PCM BasicComponent. */
    }

    port def OperationInterface {
        doc /*
         * Specialize it for every interface. Becomes a PCM OperationInterface, its actions become
         * signatures. A port typed by it is a provided role, a port typed by its conjugate (~) a
         * required role. Parameters of an action become parameters of the signature, an out parameter
         * named "result" becomes its return type.
         */
    }

    attribute def CompositeDataType {
        doc /* Specialize it for data with several parts. Its attributes become inner declarations. */
    }

    attribute def CollectionDataType {
        doc /* Specialize it for lists: attribute def Objects :> CollectionDataType { attribute :>> elements : Object; } */
        attribute elements [0..*];
    }

    // Primitive data types. Instead of these, the ones of ScalarValues may be used:
    // Integer for INT, String for STRING, Boolean for BOOL, Real for DOUBLE.
    attribute def INT :> Integer;
    attribute def STRING :> String;
    attribute def BOOL :> Boolean;
    attribute def DOUBLE :> Real;
    attribute def CHAR :> String;
    attribute def BYTE :> Integer;
    attribute def LONG :> Integer;

    // System

    part def System {
        doc /*
         * Type of the part that holds the instances. Its parts typed by a component become assembly
         * contexts, connections between their ports become assembly connectors. Its own ports become
         * roles of the system; a connection or binding from one of them to a part is a delegation.
         */
    }

    // Identity

    metadata def PcmId {
        doc /*
         * Identity of the element in Palladio or KAMP4AS. Written by sysml-bridge if the id cannot be
         * derived from the name. Keep it when renaming or moving an element. "noid:" at the start means
         * that the element has no id there.
         */
        attribute id : String;
        attribute name : String [0..1] {
            doc /* Palladio name, if it could not be used as a SysML name because it was not unique. */
        }
    }
}
