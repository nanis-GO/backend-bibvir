package com.app.backend_spring.controllers; // Verifica que sea tu paquete correcto

import java.util.List; // Verifica tu ruta

import org.springframework.beans.factory.annotation.Autowired; // Verifica tu ruta
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.backend_spring.models.Libro;
import com.app.backend_spring.services.LibroService;

@RestController
@RequestMapping("/api/libros")
@CrossOrigin(origins = "http://localhost:4200")
public class LibroController {

    @Autowired
    private LibroService libroService;

    // GET: Obtener todos los libros
    @GetMapping
    public List<Libro> getAllLibros() {
        return libroService.obtenerTodos();
    }
    // GET: Obtener un libro por su ID
    @GetMapping("/{id}")
    public Libro getLibroById(@PathVariable Long id) {
        // Le agregamos .orElse(null) para "abrir la caja"
        return libroService.obtenerPorId(id).orElse(null); 
    }
    // POST: Crear un nuevo libro
    @PostMapping
    public Libro createLibro(@RequestBody Libro libro) {
        return libroService.guardarLibro(libro);
    }

    // PUT: Actualizar un libro
    @PutMapping("/{id}")
    public Libro updateLibro(@PathVariable Long id, @RequestBody Libro libro) {
        libro.setId(id);
        return libroService.guardarLibro(libro);
    }

    // DELETE: Eliminar un libro
    @DeleteMapping("/{id}")
    public void deleteLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
    }
}