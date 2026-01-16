package pl.pjatk;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // oznacza główną klasę Spring Boot
public class SimpleHelpDeskApplication implements CommandLineRunner {

	// wstrzykujemy TicketService (Spring nam to da)
	private final TicketService ticketService;

	// konstruktor - Spring wstrzykuje TicketService
	public SimpleHelpDeskApplication(TicketService ticketService) {
		this.ticketService = ticketService;
	}

	// punkt startowy programu
	public static void main(String[] args) {
		SpringApplication.run(SimpleHelpDeskApplication.class, args);
	}

	// ta metoda uruchamia się automatycznie po starcie Springa
	@Override
	public void run(String... args) {

		// 1) tworzymy nowe zgłoszenie
		ticketService.createTicket(3, "Master");

		// 2) zmieniamy status
		ticketService.changeStatus(3, "IN_PROGRESS");

		// 3) przypisujemy pracownika
		ticketService.changeWorker(3, "Łukasz");

		// 4) wypisujemy ticket po ID
		ticketService.printTicket(3);

		// 5) przykład błędu (nie ma ID=999)
		ticketService.changeWorker(999, "Ktoś");
	}
}
