package pl.pjatk;

// To jest klasa zgłoszenia (Ticket)
// Tak jak w wypożyczalni był Car/Rental, tu mamy Ticket.
public class Ticket {

    // id zgłoszenia (unikalne)
    private int id;

    // status np. "NEW", "IN_PROGRESS", "DONE"
    private String status;

    // zgłaszający (kto zgłosił problem)
    private String reporter;

    // pracownik przypisany do zgłoszenia
    private String worker;

    // Konstruktor - tworzy nowe zgłoszenie
    // jak tworzysz Ticket, musisz podać dane
    public Ticket(int id, String status, String reporter, String worker) {
        this.id = id;
        this.status = status;
        this.reporter = reporter;
        this.worker = worker;
    }

    // GETTERY - zwracają wartości pól (czyli pozwalają odczytać dane)
    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public String getReporter() {
        return reporter;
    }

    public String getWorker() {
        return worker;
    }

    // SETTERY - pozwalają zmieniać dane w obiekcie
    // W zadaniu mamy zmieniać status -> więc setter jest potrzebny
    public void setStatus(String status) {
        this.status = status;
    }

    // W zadaniu mamy zmieniać pracownika -> więc setter jest potrzebny
    public void setWorker(String worker) {
        this.worker = worker;
    }
}
