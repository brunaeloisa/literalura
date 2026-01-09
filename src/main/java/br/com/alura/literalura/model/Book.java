package br.com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String title;

    @ManyToOne
    private Author author;

    private String language;
    private Integer downloads;

    public Book() {}

    public Book(BookData b) {
        this.title = b.title();
        this.language = b.languages().get(0);
        this.downloads = b.download_count();
    }

    public String getTitle() {
        return title;
    }

    public Integer getDownloads() {
        return downloads;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
        author.addBook(this);
    }

    @Override
    public String toString() {
        return """
                
                ------------ LIVRO -------------
                Título: %s
                Autor: %s
                Idioma: %s
                Número de downloads: %d
                --------------------------------""".formatted(title, author.getName(), language, downloads);
    }
}