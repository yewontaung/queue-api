package dev.vibe.queue;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
class DemoController {

    @GetMapping
    String index() {
        return "Hello";
    }

}
