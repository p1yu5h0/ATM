public class CashDispensingState implements State {
    private ATMMachine atmMachine;
    public CashDispensingState(ATMMachine atmMachine) {
        this.atmMachine = atmMachine;
    }
    @Override
    public void insertCard() {
        throw new UnsupportedOperationException("Card is already there, and cash despensing in progress");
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
        System.out.println("Withdrawing Money");
        System.out.println("Going to eject card state");
        this.atmMachine.setState(atmMachine.getEjectCardState());
    }
}
