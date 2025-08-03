package co.duvan.ejercicio.app.services;

import co.duvan.ejercicio.app.model.ActividadesDocument;
import co.duvan.ejercicio.app.model.UserDocument;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface UserService {

    Mono<UserDocument> save(UserDocument user);

    Mono<UserDocument> findById(String id);

    Flux<UserDocument> saveAll(Iterable<UserDocument> users);

    Mono<ActividadesDocument> saveActividad(ActividadesDocument actividad);

    Flux<ActividadesDocument> saveAllActividades(List<ActividadesDocument> actividades);

    Mono<Void> deleteById(String id);

    Flux<UserDocument> findAll();

}
