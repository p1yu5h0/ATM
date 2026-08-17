public class Main {
    public static void main(String[] args) {
        ATMMachine atmMachine = new ATMMachine();

        System.out.println("--- Starting First Transaction ---");

        // 1. ReadyState -> transitions to CardReadingState
        atmMachine.insertCard();

        // 2. CardReadingState -> transitions to CashDispensingState
        atmMachine.withdrawMoney();

        // 3. CashDispensingState -> DISPENSES CASH -> transitions to EjectCardState
        atmMachine.withdrawMoney();

        // 4. EjectCardState -> USER COLLECTS CARD -> transitions back to ReadyState
        atmMachine.ejectCard();

        System.out.println("\n--- Attempting Invalid Action ---");
        // 5. Machine is safely back in ReadyState.
        atmMachine.withdrawMoney();
    }
}