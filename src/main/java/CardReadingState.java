public class CardReadingState implements State {
    private ATMMachine atmMachine;
    public CardReadingState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }

    @Override
    public void insertCard() {
        throw new UnsupportedOperationException("Card is already there, and reading in progress");
    }

    @Override
    public void ejectCard() {
        System.out.println("Ejecting Card");
        this.atmMachine.setState(atmMachine.getEjectCardState());
    }

    @Override
    public void cancelTransaction() {
        System.out.println("Cancelling the transaction, going back to the ready state");
        this.atmMachine.setState(atmMachine.getReadyState());
    }

    @Override
    public void withdrawMoney() {
        System.out.println("Card reading is done, going to cash dispensing state");
        this.atmMachine.setState(atmMachine.getCashDespensingState());
    }
}
