package library;

public class IdleState implements TicketState {
    public void selectTicket(TicketMachine machine) {
        System.out.println("Ticket selected");
        machine.setState(new WaitingForMoneyState());
    }
    public void insertMoney(TicketMachine machine, double amount) {
        System.out.println("Please select ticket first");
    }
    public void dispenseTicket(TicketMachine machine) {
        System.out.println("Cannot dispense ticket");
    }
    public void cancelTransaction(TicketMachine machine) {
        System.out.println("No transaction to cancel");
    }
}