package pl.pjatk;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component // Spring tworzy automatycznie ten obiekt (bean)
public class TicketStorage {

    // Lista przechowuje wszystkie zgłoszenia
    // To jest magazyn jak CarStorage / RentalStorage w wypożyczalni
    private final List<Ticket> tickets = new ArrayList<>();

    // Konstruktor - startowe dane (żeby było co sprawdzać)
    public TicketStorage() {

        // dodajemy przykładowe zgłoszenia do listy
        tickets.add(new Ticket(1, "NEW", "Michał", "Brak"));
        tickets.add(new Ticket(2, "IN_PROGRESS", "Dominika", "Arek"));
    }

    // Zwraca wszystkie zgłoszenia (lista)
    public List<Ticket> getAll() {
        return tickets;
    }

    // Dodaje nowe zgłoszenie do listy
    public void save(Ticket ticket) {
        tickets.add(ticket);
    }
}
