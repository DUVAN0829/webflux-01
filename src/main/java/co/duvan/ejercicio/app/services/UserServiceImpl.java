package co.duvan.ejercicio.app.services;

import co.duvan.ejercicio.app.model.ActividadesDocument;
import co.duvan.ejercicio.app.model.UserDocument;
import co.duvan.ejercicio.app.repositories.ActividadesRepository;
import co.duvan.ejercicio.app.repositories.UserRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    //* Vars
    private final UserRepository repository;
    private final ActividadesRepository actRepository;

    //* Constructor
    public UserServiceImpl(UserRepository repository, ActividadesRepository actividadesRepository) {
        this.repository = repository;
        this.actRepository = actividadesRepository;
    }

    //* Methods
    @Override
    public Mono<UserDocument> save(UserDocument user) {
        return repository.save(user);
    }

    @Override
    public Mono<UserDocument> findById(String id) {
        return repository.findById(id);
    }

    @Override
    public Flux<UserDocument> saveAll(Iterable<UserDocument> users) {
        return repository.saveAll(users);
    }

    @Override
    public Mono<ActividadesDocument> saveActividad(ActividadesDocument actividad) {

        return actRepository.save(actividad);

    }

    @Override
    public Flux<ActividadesDocument> saveAllActividades(List<ActividadesDocument> actividades) {

        return actRepository.saveAll(actividades);

    }

    @Override
    public Mono<Void> deleteById(String id) {
        return repository.deleteById(id);
    }

    @Override
    public Flux<UserDocument> findAll() {
        return repository.findAll();
    }

}
