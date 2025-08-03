package co.duvan.ejercicio.app.controller;

import co.duvan.ejercicio.app.model.ActividadesDocument;
import co.duvan.ejercicio.app.model.UserDocument;
import co.duvan.ejercicio.app.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/user")
public class UserController {

    //* Vars
    private final UserService service;

    //* Constructor
    public UserController(UserService service) {
        this.service = service;
    }

    //* Methods
    @GetMapping
    public Mono<ResponseEntity<Flux<UserDocument>>> findAll() {
        return Mono.just(ResponseEntity.ok(service.findAll()));
    }

    @GetMapping("/{id}")
    public Mono<ResponseEntity<Map<String, String>>> findById(@PathVariable String id) {

        return service.findById(id).map(user -> {

            Map<String, String> json = new HashMap<>();
            json.put("name", user.getName().toUpperCase());

            return ResponseEntity.ok(json);

        }).defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("Error", "User not found")));

    }

    @GetMapping("/act/{userId}")
    public Mono<ResponseEntity<Object>> actividadesUsuario(@PathVariable String userId) {

        return service.findById(userId)
                .map(user -> ResponseEntity.ok((Object) user.getActividades().get(0)))
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("Error", "User not found")));

    }


    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteById(@PathVariable String id) {

        return service.findById(id)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("¡Error! user not found")))
                .flatMap(user -> service.deleteById(user.getId())
                        .then(Mono.just(ResponseEntity.noContent().build())));

    }

}
