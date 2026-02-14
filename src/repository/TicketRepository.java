package repository;

import model.Ticket;
import java.util.List;

public interface TicketRepository {
    void saveTicket(Ticket ticket);
    Ticket findTicketById(String ticketId);
    void removeTicket(String ticketId);
    boolean isVehicleParked(String vehicleNumber);
    List<Ticket> getAllTickets();
}
