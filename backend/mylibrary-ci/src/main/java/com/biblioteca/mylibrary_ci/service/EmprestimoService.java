package com.biblioteca.mylibrary_ci.service;

import com.biblioteca.mylibrary_ci.model.*;
import com.biblioteca.mylibrary_ci.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepo;
    
    @Autowired
    private LivroRepository livroRepo;

    public Emprestimo emprestar(Emprestimo emprestimo) {
        Livro livro = livroRepo.findById(emprestimo.getLivro().getId()).orElseThrow();
        
        if (livro.getStatus() == StatusLivro.EMPRESTADO) {
            throw new RuntimeException("RN07: Livro já está emprestado."); // [cite: 260]
        }

        livro.setStatus(StatusLivro.EMPRESTADO); // RN05 [cite: 260]
        livroRepo.save(livro);
        
        emprestimo.setDataEmprestimo(LocalDate.now());
        return emprestimoRepo.save(emprestimo);
    }

    public Emprestimo devolver(Long emprestimoId) {
        Emprestimo emprestimo = emprestimoRepo.findById(emprestimoId).orElseThrow();
        Livro livro = emprestimo.getLivro();

        livro.setStatus(StatusLivro.DISPONIVEL); // RN06 [cite: 260]
        livroRepo.save(livro);

        emprestimo.setDataDevolucaoEfetiva(LocalDate.now());
        return emprestimoRepo.save(emprestimo);
    }
}