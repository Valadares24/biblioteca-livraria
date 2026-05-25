package com.biblioteca.mylibrary_ci.repository;

import com.biblioteca.mylibrary_ci.model.Livro;
import com.biblioteca.mylibrary_ci.enums.StatusLivro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    // CA02.3 e CA02.4: Filtros e Buscas [cite: 209, 210]
    List<Livro> findByCategoriaIdAndStatus(Long categoriaId, StatusLivro status);
    List<Livro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String autor);
}