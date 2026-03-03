package app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Mono<String> hello() {
        return Mono.fromCallable(() -> {
            String result = App.run();
            return "Hello World! " + result;
        }).onErrorResume(e -> Mono.just("Hello World! Error: " + e.getMessage()));
    }
}
