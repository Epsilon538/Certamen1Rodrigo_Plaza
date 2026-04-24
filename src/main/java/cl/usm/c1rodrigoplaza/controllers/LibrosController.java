package cl.usm.c1rodrigoplaza.controllers;

import cl.usm.c1rodrigoplaza.entities.Libro;
import cl.usm.c1rodrigoplaza.services.LibrosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LibrosController {

    @Autowired
    private LibrosService librosService;

    @GetMapping("/libros")
    public ResponseEntity<?> getAll(@RequestParam(required = false) String search) {
        try {
            List<Libro> libros;
            if (search != null && !search.isEmpty()) {
                libros = librosService.buscarPorCoincidencias(search);
            } else {
                libros = librosService.listarTodos();
            }
            return ResponseEntity.ok(libros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al obtener los libros: " + e.getMessage());
        }
    }
    @PostMapping("/crearLibro")
    public ResponseEntity<?> createLibro(@RequestBody Libro libro) {
        try {
            Libro guardado = librosService.guardar(libro);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
    @GetMapping("/libros/{autor}")
    public ResponseEntity<?> findByAutor(@PathVariable String autor) {
        try {
            List<Libro> libros = librosService.buscarPorAutorExacto(autor);
            if (libros.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron libros de este autor.");
            }
            return ResponseEntity.ok(libros);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}
