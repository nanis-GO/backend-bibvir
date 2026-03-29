package com.app.backend_spring.repositories; // O el nombre de tu paquete

import org.springframework.data.jpa.repository.JpaRepository; // <-- ¡ESTO ES VITAL!
import org.springframework.stereotype.Repository;

import com.app.backend_spring.models.Libro;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    // Debe tener <Libro, Long> al final
}