package pl.pjatk;

import org.springframework.stereotype.Component;

@Component // Spring zrobi obiekt TicketService automatycznie
public class TicketService {

    // service korzysta ze storage (czyli przechowalni)
    private final TicketStorage ticketStorage;

    // konstruktor - Spring wstrzykuje tutaj TicketStorage
    public TicketService(TicketStorage ticketStorage) {
        this.ticketStorage = ticketStorage;
    }

    // --------------------------------------------
    // 1) Tworzenie nowego zgłoszenia
    // --------------------------------------------
    public Ticket createTicket(int id, String reporter) {

        // sprawdzamy czy już istnieje zgłoszenie o takim ID
        // jeśli istnieje, to nie tworzymy drugiego
        if (getTicketById(id) != null) {
            System.out.println("BŁĄD: zgłoszenie o ID=" + id + " już istnieje.");
            return null; // null = nie udało się utworzyć
        }

        // tworzymy nowe zgłoszenie
        // status startowy ustawiamy na "NEW"
        // worker na "Brak" bo nikt jeszcze się tym nie zajmuje
        Ticket newTicket = new Ticket(id, "NEW", reporter, "Brak");

        // zapisujemy do magazynu
        ticketStorage.save(newTicket);

        // komunikat dla użytkownika
        System.out.println("OK: utworzono zgłoszenie ID=" + id);

        // zwracamy utworzone zgłoszenie
        return newTicket;
    }

    // --------------------------------------------
    // 2) Zmiana statusu zgłoszenia
    // --------------------------------------------
    public boolean changeStatus(int id, String newStatus) {

        // szukamy ticket po ID
        Ticket ticket = getTicketById(id);

        // jeśli nie znaleziono -> błąd
        if (ticket == null) {
            System.out.println("BŁĄD: nie ma zgłoszenia o ID=" + id);
            return false; // false = operacja nieudana
        }

        // jeśli znaleziono -> zmieniamy status
        ticket.setStatus(newStatus);

        System.out.println("OK: zmieniono status zgłoszenia ID=" + id + " na " + newStatus);
        return true; // true = operacja udana
    }

    // --------------------------------------------
    // 3) Zmiana pracownika przypisanego do zgłoszenia
    // --------------------------------------------
    public boolean changeWorker(int id, String newWorker) {

        // szukamy ticket po ID
        Ticket ticket = getTicketById(id);

        // jeśli nie znaleziono -> błąd
        if (ticket == null) {
            System.out.println("BŁĄD: nie ma zgłoszenia o ID=" + id);
            return false;
        }

        // jeśli znaleziono -> ustawiamy nowego pracownika
        ticket.setWorker(newWorker);

        System.out.println("OK: zmieniono pracownika zgłoszenia ID=" + id + " na " + newWorker);
        return true;
    }

    // --------------------------------------------
    // 4) Wypisanie zgłoszenia o danym ID
    // --------------------------------------------
    public Ticket printTicket(int id) {

        // szukamy ticket po ID
        Ticket ticket = getTicketById(id);

        // jeśli brak -> błąd
        if (ticket == null) {
            System.out.println("BŁĄD: brak zgłoszenia o ID=" + id);
            return null;
        }

        // jeśli jest -> wypisujemy wszystkie dane
        System.out.println("Zgłoszenie ID=" + ticket.getId()
                + " | Status=" + ticket.getStatus()
                + " | Reporter=" + ticket.getReporter()
                + " | Worker=" + ticket.getWorker());

        // zwracamy ticket (na wypadek gdyby ktoś chciał dalej użyć)
        return ticket;
    }

    // --------------------------------------------
    // METODA POMOCNICZA: szukanie ticketu po ID
    // --------------------------------------------
    private Ticket getTicketById(int id) {

        // pobieramy wszystkie tickety ze storage
        for (Ticket t : ticketStorage.getAll()) {

            // jeśli znajdziemy ten sam ID, zwracamy ten obiekt
            if (t.getId() == id) {
                return t;
            }
        }

        // jeśli nie znaleziono -> null
        return null;
    }
}
