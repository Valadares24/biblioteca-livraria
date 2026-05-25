package com.biblioteca.mylibrary_ci.service;

import com.biblioteca.mylibrary_ci.model.Categoria;
import com.biblioteca.mylibrary_ci.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repository;

    public List<Categoria> listar() { return repository.findAll(); }

    public Categoria salvar(Categoria categoria) {
        if (repository.existsByNome(categoria.getNome())) {
            throw new RuntimeException("RN01: Nome da categoria já existe."); // [cite: 256]
        }
        return repository.save(categoria);
    }

    public void excluir(Long id) {
        Categoria cat = repository.findById(id).orElseThrow();
        if (cat.getLivros() != null && !cat.getLivros().isEmpty()) {
            throw new RuntimeException("RN02: Não é possível excluir categoria com livros vinculados."); // [cite: 257]
        }
        repository.delete(cat);
    }
}