package com.biblioteca.mylibrary_ci.repository;

import com.biblioteca.mylibrary_ci.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    boolean existsByNome(String nome);
}