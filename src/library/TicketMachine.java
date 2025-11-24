package library;

public class TicketMachine {
    private TicketState state;

    public TicketMachine() {
        state = new IdleState();
    }

    public void setState(TicketState state) { this.state = state; }

    public void selectTicket() { state.selectTicket(this); }
    public void insertMoney(double amount) { state.insertMoney(this, amount); }
    public void dispenseTicket() { state.dispenseTicket(this); }
    public void cancelTransaction() { state.cancelTransaction(this); }
}