package com.literalura.biblo.models;

import com.google.gson.annotations.SerializedName;
import com.literalura.biblo.dto.LibroDTO;
import jakarta.persistence.*;

@Entity
@Table(name = "libro")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idlibro;
    private String titulo;
    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;
    private String idioma;
    private Integer descargas;

    public Libro(){}

    public Libro(Long idLibro, String titulo, Autor autor, String idioma, Integer descargas) {
        this.idlibro = idLibro;
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.descargas = descargas;
    }

    public Libro(LibroDTO libro){
        this.titulo= libro.titulo();
        this.descargas= libro.descargas();
        this.idioma=libro.idioma().get(0);
    }

    public Long getIdLibro() {
        return idlibro;
    }

    public void setIdLibro(Long idLibro) {
        this.idlibro = idLibro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getDescargas() {
        return descargas;
    }

    public void setDescargas(Integer descargas) {
        this.descargas = descargas;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "idLibro=" + idlibro +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", idioma='" + idioma + '\'' +
                ", descargas=" + descargas +
                '}';
    }
}
