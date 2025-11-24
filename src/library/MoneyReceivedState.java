package library;

public class MoneyReceivedState implements TicketState {
    public void selectTicket(TicketMachine machine) {
        System.out.println("Ticket already selected");
    }
    public void insertMoney(TicketMachine machine, double amount) {
        System.out.println("Money already received");
    }
    public void dispenseTicket(TicketMachine machine) {
        System.out.println("Dispensing ticket");
        machine.setState(new TicketDispensedState());
    }
    public void cancelTransaction(TicketMachine machine) {
        System.out.println("Transaction canceled");
        machine.setState(new TransactionCanceledState());
    }
}