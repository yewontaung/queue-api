package dev.vibe.queue.counters;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:ticket-repository-tests;DB_CLOSE_DELAY=-1",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
@Transactional
class TicketRepositoryTests {

    @Autowired
    private TicketRepo ticketRepo;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    void newCountersHaveSafeShopNameDefault() {
        assertThat(new Counter().getShopName()).isEqualTo("Shop");
    }

    @Test
    void persistsTicketAndItsQueueFields() {
        var counter = new Counter();
        counter.setShopName("Corner Shop");
        entityManager.persist(counter);
        entityManager.flush();
        entityManager.clear();
        counter = entityManager.find(Counter.class, counter.getId());

        var ticket = new Ticket();
        ticket.setCounter(counter);
        ticket.setServiceDate(LocalDate.of(2026, 12, 15));
        ticket.setTokenNumber(1);
        ticket.setIdempotencyKey("scan-1");

        var saved = ticketRepo.saveAndFlush(ticket);
        var loaded = ticketRepo.findById(saved.getId()).orElseThrow();

        assertThat(loaded.getCounter().getShopName()).isEqualTo("Corner Shop");
        assertThat(loaded.getServiceDate()).isEqualTo(LocalDate.of(2026, 12, 15));
        assertThat(loaded.getTokenNumber()).isEqualTo(1);
        assertThat(loaded.getStatus()).isEqualTo(TicketStatus.WAITING);
        assertThat(loaded.getIdempotencyKey()).isEqualTo("scan-1");
    }
}
