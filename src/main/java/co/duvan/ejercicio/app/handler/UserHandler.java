package co.duvan.ejercicio.app.handler;

import co.duvan.ejercicio.app.model.UserDocument;
import co.duvan.ejercicio.app.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Date;

@Component
public class UserHandler {

    //* Vars
    private final UserService service;

    //* Constructor
    public UserHandler(UserService service) {
        this.service = service;
    }

    //* Methods
    public Mono<ServerResponse> list(ServerRequest request) {
        return ServerResponse.ok().body(service.findAll(), UserDocument.class);
    }

    public Mono<ServerResponse> ver(ServerRequest request) {

        String id = request.pathVariable("id");

        return service.findById(id).flatMap(user -> ServerResponse.ok().bodyValue(user))
                .switchIfEmpty(ServerResponse.notFound().build());

    }


    public Mono<ServerResponse> create(ServerRequest request) {

        Mono<UserDocument> user = request.bodyToMono(UserDocument.class);

        return user.flatMap(p -> {
            p.setCreateAt(new Date());
            return service.save(p);
        }).flatMap(u -> ServerResponse.status(HttpStatus.CREATED).bodyValue(u));

    }

    public Mono<ServerResponse> editar(ServerRequest request) {

        Mono<UserDocument> user = request.bodyToMono(UserDocument.class);

        String id = request.pathVariable("id");

        Mono<UserDocument> userDb = service.findById(id);

        return user.zipWith(userDb, (req, db) -> {
                    db.setName(req.getName());
                    db.setActividades(req.getActividades());
                    return db;
                }).flatMap(u -> ServerResponse.status(HttpStatus.CREATED).body(service.save(u), UserDocument.class))
                .switchIfEmpty(ServerResponse.notFound().build());

    }

    public Mono<ServerResponse> eliminar(ServerRequest request) {

        String id = request.pathVariable("id");

        Mono<UserDocument> productDb = service.findById(id);

        return productDb.flatMap(p -> service.deleteById(id).then(ServerResponse.noContent().build()))
                .switchIfEmpty(ServerResponse.notFound().build());

    }

}
