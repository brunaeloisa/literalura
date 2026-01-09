package br.com.alura.literalura.repository;

import br.com.alura.literalura.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByTitleContainingIgnoreCase(String bookTitle);
    List<Book> findByLanguageIgnoreCase(String language);
    Boolean existsByTitle(String title);
    List<Book> findTop5ByOrderByDownloadsDesc();
}
