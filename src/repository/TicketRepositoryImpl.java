package repository;

import model.Ticket;
import java.util.*;

public class TicketRepositoryImpl implements TicketRepository {
    private Map<String, Ticket> tickets;

    public TicketRepositoryImpl() {
        this.tickets = new HashMap<>();
    }

    @Override
    public void saveTicket(Ticket ticket) {
        tickets.put(ticket.getTicketId(), ticket);
    }

    @Override
    public Ticket findTicketById(String ticketId) {
        return tickets.get(ticketId);
    }

    @Override
    public void removeTicket(String ticketId) {
        tickets.remove(ticketId);
    }

    @Override
    public boolean isVehicleParked(String vehicleNumber) {
        for (Ticket ticket : tickets.values()) {
            if (ticket.getVehicleNumber().equals(vehicleNumber)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Ticket> getAllTickets() {
        return new ArrayList<>(tickets.values());
    }
}
