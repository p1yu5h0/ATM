public class EjectCardState implements State {
    private ATMMachine atmMachine;

    public EjectCardState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard() {
        System.out.println("Card is currently ejecting. You cannot insert a new card.");
    }

    @Override
    public void ejectCard() {
        System.out.println("Card collected by user.");
        System.out.println("Returning to Ready State for the next customer.");
        this.atmMachine.setState(atmMachine.getReadyState());
    }

    @Override
    public void cancelTransaction() {
        System.out.println("Transaction is already complete. Please collect your card.");
    }

    @Override
    public void withdrawMoney() {
        System.out.println("Transaction complete. Please collect your card first.");
    }
}