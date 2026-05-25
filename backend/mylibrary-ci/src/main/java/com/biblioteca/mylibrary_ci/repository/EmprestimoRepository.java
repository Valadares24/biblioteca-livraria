package com.biblioteca.mylibrary_ci.repository;

import com.biblioteca.mylibrary_ci.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
    // RN08: Atrasado = prevista < hoje E efetiva = null [cite: 261]
    @Query("SELECT e FROM Emprestimo e WHERE e.dataDevolucaoPrevista < :hoje AND e.dataDevolucaoEfetiva IS NULL")
    List<Emprestimo> findAtrasados(LocalDate hoje);
}