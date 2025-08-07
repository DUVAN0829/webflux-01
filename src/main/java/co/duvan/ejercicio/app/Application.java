package co.duvan.ejercicio.app;

import co.duvan.ejercicio.app.model.ActividadesDocument;
import co.duvan.ejercicio.app.model.UserDocument;
import co.duvan.ejercicio.app.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@SpringBootApplication
public class Application implements CommandLineRunner {

    //* Vars
    private final UserService service;

    private final ReactiveMongoTemplate mongoTemplate;

    private static final Logger log = LoggerFactory.getLogger(Application.class);

    //* Constructor
    public Application(UserService service, ReactiveMongoTemplate mongoTemplate) {
        this.service = service;
        this.mongoTemplate = mongoTemplate;
    }

    //* Methods
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        mongoTemplate.dropCollection("users").subscribe();
        mongoTemplate.dropCollection("actividades").subscribe();

        //* Actividades
        List<ActividadesDocument> actividadesDuvan = Arrays.asList(
                new ActividadesDocument("Estudiar"),
                new ActividadesDocument("Desayunar")
        );

        List<ActividadesDocument> actividadesKatha = Arrays.asList(
                new ActividadesDocument("Gym"),
                new ActividadesDocument("Desayunar"),
                new ActividadesDocument("Trabajar")
        );

        //* Users
        UserDocument duvan08 = new UserDocument("Duván08");
        duvan08.setActividades(actividadesDuvan);
        UserDocument katha29 = new UserDocument("Katha29");
        katha29.setActividades(actividadesKatha);


        Flux.just(actividadesDuvan, actividadesKatha)
                .flatMap(service::saveAllActividades)
                .thenMany(Flux.just(duvan08, katha29)
                        .flatMap(user -> {
                            log.info("User Created {}", user.getName());
                            return service.save(user);
                        })
                ).thenMany(service.findAll().flatMap(user -> service.findById(user.getId())))
                .subscribe(System.out::println);



    }

}
