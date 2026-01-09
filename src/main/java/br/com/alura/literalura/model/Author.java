package br.com.alura.literalura.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Book> books = new ArrayList<>();

    private Integer birthYear;
    private Integer deathYear;

    public Author() {}

    public Author(AuthorData author) {
        this.name = author.name();
        this.birthYear = author.birth_year();
        this.deathYear = author.death_year();
    }

    public String getName() {
        return name;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public String toString() {
        String bookList = books.stream()
                .map(Book::getTitle)
                .collect(Collectors.joining(", "));

        return """
                
                Autor(a): %s
                Ano de nascimento: %s
                Ano de falecimento: %s
                Livros: [%s]""".formatted(name, birthYear, deathYear, bookList);
    }
}