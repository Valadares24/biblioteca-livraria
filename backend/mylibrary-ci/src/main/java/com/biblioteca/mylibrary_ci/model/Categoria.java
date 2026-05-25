package com.biblioteca.mylibrary_ci.model;

import jakarta.persistence.*;
import java.util.List;
import com.biblioteca.mylibrary_ci.enums.StatusLivro;
import com.biblioteca.mylibrary_ci.model.Livro;


@Entity
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 245]

    @Column(unique = true, nullable = false)
    private String nome; // RN01: Nome categoria único [cite: 256]

    private String descricao; // [cite: 245]

    // Relacionamento bi-direcional para facilitar validação da RN02
    @OneToMany(mappedBy = "categoria")
    private List<Livro> livros;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public List<Livro> getLivros() { return livros; }
    public void setLivros(List<Livro> livros) { this.livros = livros; }
}