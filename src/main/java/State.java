public interface State {
    void insertCard();
    void ejectCard();
    void cancelTransaction();
    void withdrawMoney();
}
