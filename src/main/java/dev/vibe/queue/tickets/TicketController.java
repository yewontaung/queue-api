package dev.vibe.queue.tickets;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("tickets")
class TicketController {

    private final TicketService ticketService;

    @GetMapping("{code}")
    TicketDetail detail(@PathVariable String code) {
        return ticketService.findDetailByCode(code);
    }

    @GetMapping("{code}/position")
    TicketPositionResponse position(@PathVariable String code) {
        return ticketService.findPositionByCode(code);
    }
}
