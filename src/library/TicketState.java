package library;

public interface TicketState {
    void selectTicket(TicketMachine machine);
    void insertMoney(TicketMachine machine, double amount);
    void dispenseTicket(TicketMachine machine);
    void cancelTransaction(TicketMachine machine);
}