package com.biblioteca.mylibrary_ci.service;

import com.biblioteca.mylibrary_ci.model.Livro;
import com.biblioteca.mylibrary_ci.model.StatusLivro;
import com.biblioteca.mylibrary_ci.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    private LivroRepository repository;

    public Livro salvar(Livro livro) {
        livro.setStatus(StatusLivro.DISPONIVEL); // RN03 [cite: 258]
        return repository.save(livro);
    }

    public void excluir(Long id) {
        Livro livro = repository.findById(id).orElseThrow();
        if (livro.getStatus() != StatusLivro.DISPONIVEL) {
            throw new RuntimeException("RN04: Só é possível excluir livro DISPONIVEL."); // [cite: 259]
        }
        repository.delete(livro);
    }
}