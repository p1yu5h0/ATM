public class ReadyState implements State {
    private ATMMachine atmMachine;
    public ReadyState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }
    @Override
    public void insertCard() {
        this.atmMachine.setState(atmMachine.getCardReadingState());
    }

    @Override
    public void ejectCard() {
        System.out.println("First insert the card to eject");
    }

    @Override
    public void cancelTransaction() {
        System.out.println("Cancelling the transaction");
    }

    @Override
    public void withdrawMoney() {
        System.out.println("First add card, to withdraw money");
    }
}
