package co.duvan.ejercicio.app.repositories;

import co.duvan.ejercicio.app.model.UserDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface UserRepository extends ReactiveMongoRepository<UserDocument, String> {
}
