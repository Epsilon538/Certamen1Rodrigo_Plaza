package cl.usm.c1rodrigoplaza.entities;


import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

@Document(collection = "libros")
public class Libro implements Serializable {

    private String titulo;
    private String autor;
    private String ISBN;
    private int paginas;
    private String categoria;
}
