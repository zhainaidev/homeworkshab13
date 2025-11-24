package library;

public class TicketDispensedState implements TicketState {
    public void selectTicket(TicketMachine machine) {
        System.out.println("Transaction complete");
    }
    public void insertMoney(TicketMachine machine, double amount) {
        System.out.println("Transaction complete");
    }
    public void dispenseTicket(TicketMachine machine) {
        System.out.println("Ticket already dispensed");
    }
    public void cancelTransaction(TicketMachine machine) {
        System.out.println("Cannot cancel, ticket dispensed");
    }
}