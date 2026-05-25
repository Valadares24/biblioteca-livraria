package com.biblioteca.mylibrary_ci.model;

import jakarta.persistence.*;

@Entity
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 246]

    private String titulo; // [cite: 246]
    private String autor; // [cite: 246]
    private String isbn; // [cite: 246]
    private Integer ano; // [cite: 246]

    @Enumerated(EnumType.STRING)
    private StatusLivro status = StatusLivro.DISPONIVEL; // RN03: Status inicial [cite: 258]

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria; // FK [cite: 246]

    // Getters e Setters omitidos para brevidade (Gere-os na sua IDE)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public StatusLivro getStatus() { return status; }
    public void setStatus(StatusLivro status) { this.status = status; }
    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}