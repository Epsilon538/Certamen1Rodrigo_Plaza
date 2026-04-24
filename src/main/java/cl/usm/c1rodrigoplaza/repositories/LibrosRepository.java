package cl.usm.c1rodrigoplaza.repositories;

import cl.usm.c1rodrigoplaza.entities.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibrosRepository extends MongoRepository<Libro, String> {
    Libro findByISBN(String ISBN);
}