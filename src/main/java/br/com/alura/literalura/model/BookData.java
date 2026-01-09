package br.com.alura.literalura.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record BookData(String title, List<String> languages, List<AuthorData> authors, Integer download_count) {
    @Override
    public String toString() {
        return """
                ------------ LIVRO -------------
                Título: %s
                Autor: %s
                Idioma: %s
                Número de downloads: %d
                --------------------------------
                """.formatted(title, authors.get(0).name(), languages.get(0), download_count);
    }
}
