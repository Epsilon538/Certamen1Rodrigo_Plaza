package cl.usm.c1rodrigoplaza.services;

import cl.usm.c1rodrigoplaza.entities.Libro;
import cl.usm.c1rodrigoplaza.repositories.LibrosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibrosService {

    @Autowired
    private LibrosRepository librosRepository;

    public List<Libro> listarTodos() {
        return librosRepository.findAll();
    }

    public Libro guardar(Libro libro) throws Exception {
        Libro libroExistente = librosRepository.findByISBN(libro.getISBN());
        if (libroExistente != null) {
            throw new Exception("El ISBN ingresado ya existe.");
        }

        if (libro.getTitulo() == null || libro.getTitulo().isBlank()) {
            throw new Exception("El Título es obligatorio.");
        }
        if (libro.getAutor() == null || libro.getAutor().isBlank()) {
            throw new Exception("El Autor es obligatorio.");
        }
        if (libro.getCategoria() == null || libro.getCategoria().isBlank()) {
            throw new Exception("La Categoría es obligatoria.");
        }
        if (libro.getISBN() == null || libro.getISBN().length() != 13) {
            throw new Exception("El ISBN es obligatorio y debe tener exactamente 13 caracteres.");
        }
        if (libro.getPaginas() <= 10) {
            throw new Exception("La cantidad de páginas debe ser mayor que 10.");
        }
        return librosRepository.save(libro);
    }

    public List<Libro> buscarPorAutorExacto(String autor) {
        return librosRepository.findAll().stream()
                .filter(l -> l.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Libro> buscarPorCoincidencias(String search) {
        String query = search.toLowerCase();
        return librosRepository.findAll().stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(query) ||
                        l.getAutor().toLowerCase().contains(query))
                .collect(Collectors.toList());
    }
}
