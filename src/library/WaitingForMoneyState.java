package library;

public class WaitingForMoneyState implements TicketState {
    public void selectTicket(TicketMachine machine) {
        System.out.println("Ticket already selected");
    }
    public void insertMoney(TicketMachine machine, double amount) {
        System.out.println("Money inserted: " + amount);
        machine.setState(new MoneyReceivedState());
    }
    public void dispenseTicket(TicketMachine machine) {
        System.out.println("Cannot dispense ticket yet");
    }
    public void cancelTransaction(TicketMachine machine) {
        System.out.println("Transaction canceled");
        machine.setState(new TransactionCanceledState());
    }
}