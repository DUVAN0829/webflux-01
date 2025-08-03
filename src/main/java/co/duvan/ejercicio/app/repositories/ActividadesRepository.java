package co.duvan.ejercicio.app.repositories;

import co.duvan.ejercicio.app.model.ActividadesDocument;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

public interface ActividadesRepository extends ReactiveMongoRepository<ActividadesDocument, String> {
}
