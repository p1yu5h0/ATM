public class ATMMachine {
    private State currentState;

    private State readyState;
    private State cardReadingState;
    private State cardDespensingState;
    private State ejectCardState;
    public ATMMachine() {
        this.readyState = new ReadyState(this);
        this.cardReadingState = new CardReadingState(this);
        this.cardDespensingState = new CashDispensingState(this);
        this.ejectCardState = new EjectCardState(this);
        this.currentState = this.readyState;
    }
    public void setState(State state) {
        this.currentState = state;
    }

    public State getReadyState() {
        return readyState;
    }

    public State getCardReadingState() {
        return cardReadingState;
    }

    public State getCashDespensingState() {
        return cardDespensingState;
    }

    public State getEjectCardState() {
        return ejectCardState;
    }

    public State getCurrentState() {
        return currentState;
    }
    public void insertCard() {
        this.currentState.insertCard();
    }
    public void ejectCard() {
        this.currentState.ejectCard();
    }
    public void cancelTransaction() {
        this.currentState.cancelTransaction();
    }
    public void withdrawMoney() {
        this.currentState.withdrawMoney();
    }
}
