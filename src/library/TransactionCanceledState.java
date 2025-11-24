package library;

public class TransactionCanceledState implements TicketState {
    public void selectTicket(TicketMachine machine) {
        System.out.println("Start new transaction");
        machine.setState(new IdleState());
    }
    public void insertMoney(TicketMachine machine, double amount) {
        System.out.println("Transaction canceled, cannot insert money");
    }
    public void dispenseTicket(TicketMachine machine) {
        System.out.println("Transaction canceled, cannot dispense ticket");
    }
    public void cancelTransaction(TicketMachine machine) {
        System.out.println("Transaction already canceled");
    }
}