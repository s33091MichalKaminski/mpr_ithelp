package pl.pjatk;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest // odpala cały Spring Boot
class TicketServiceIT {

    // Spring wstrzyknie prawdziwy TicketService
    @Autowired
    private TicketService ticketService;

    @Test
    void shouldCreateTicketInSpringContext() {

        // tworzymy ticket w prawdziwym Springu
        Ticket ticket = ticketService.createTicket(10, "Master");

        // sprawdzamy czy ticket powstał
        assertThat(ticket).isNotNull();

        // sprawdzamy czy ma poprawne ID
        assertThat(ticket.getId()).isEqualTo(10);
    }
}
