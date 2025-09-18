package com.example.ac1mobile;

public class Livro {
    private String titulo;
    private String autor;
    private Boolean lido;

    public Livro() {
    }

    public Livro(String titulo, String autor, Boolean lido) {
        this.titulo = titulo;
        this.autor = autor;
        this.lido = lido;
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

    public Boolean getLido() {
        return lido;
    }

    public void setLido(Boolean lido) {
        this.lido = lido;
    }
}
