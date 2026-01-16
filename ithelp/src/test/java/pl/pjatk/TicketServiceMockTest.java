package pl.pjatk;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class) // włącza Mockito w JUnit
class TicketServiceMockTest {

    // mock = udajemy TicketStorage (nie używamy prawdziwej listy)
    @Mock
    private TicketStorage ticketStorage;

    // InjectMocks = tworzy TicketService i wstrzykuje do niego mocki
    @InjectMocks
    private TicketService ticketService;

    @Test
    void shouldReturnFalse_whenTicketNotFound() {

        // ustawiamy: storage zwraca pustą listę -> nie ma zgłoszeń
        when(ticketStorage.getAll()).thenReturn(List.of());

        // próbujemy zmienić status ID=1, ale go nie ma
        boolean result = ticketService.changeStatus(1, "DONE");

        // oczekujemy false
        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnTrue_whenTicketExists() {

        // tworzymy jeden przykładowy ticket
        Ticket t1 = new Ticket(1, "NEW", "Michał", "Brak");

        // ustawiamy: storage zwraca listę z tym ticketem
        when(ticketStorage.getAll()).thenReturn(List.of(t1));

        // zmieniamy status
        boolean result = ticketService.changeStatus(1, "DONE");

        // oczekujemy true
        assertThat(result).isTrue();

        // i dodatkowo sprawdzamy czy status naprawdę się zmienił
        assertThat(t1.getStatus()).isEqualTo("DONE");
    }
}
