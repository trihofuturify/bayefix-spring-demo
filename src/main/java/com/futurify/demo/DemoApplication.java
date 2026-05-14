package com.futurify.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@SpringBootApplication
@RestController
public class DemoApplication {

    private final Map<Long, Map<String, Object>> books = new ConcurrentHashMap<>(Map.of(
        1L, Map.of("id", 1L, "title", "Pragmatic Programmer", "author", "Hunt"),
        2L, Map.of("id", 2L, "title", "Clean Code", "author", "Martin")
    ));

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/")
    public Map<String, Object> root() {
        return Map.of("app", "bayefix-spring-demo", "endpoints", java.util.List.of("/", "/health", "/books", "/books/{id}"));
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @GetMapping("/books")
    public Map<String, Object> list() {
        return Map.of("books", books.values());
    }

    @GetMapping("/books/{id}")
    public Map<String, Object> get(@PathVariable Long id) {
        var b = books.get(id);
        if (b == null) throw new BookNotFoundException();
        return b;
    }

    @ResponseStatus(code = org.springframework.http.HttpStatus.NOT_FOUND, reason = "book not found")
    static class BookNotFoundException extends RuntimeException {}
}
