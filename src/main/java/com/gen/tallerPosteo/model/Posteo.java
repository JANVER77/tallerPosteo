package com.gen.tallerPosteo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Posteo")
public class Posteo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPosteo;
    private String titulo;
    private String autor;

    public Posteo() {
    }

    public Posteo(Long idPosteo, String titulo, String autor) {
        this.idPosteo = idPosteo;
        this.titulo = titulo;
        this.autor = autor;
    }

    public Long getIdPosteo() {
        return idPosteo;
    }

    public void setIdPosteo(Long idPosteo) {
        this.idPosteo = idPosteo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
