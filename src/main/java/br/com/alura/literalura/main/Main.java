package br.com.alura.literalura.main;

import br.com.alura.literalura.model.Author;
import br.com.alura.literalura.model.AuthorData;
import br.com.alura.literalura.model.Book;
import br.com.alura.literalura.model.BookData;
import br.com.alura.literalura.repository.AuthorRepository;
import br.com.alura.literalura.repository.BookRepository;
import br.com.alura.literalura.service.ApiClient;
import br.com.alura.literalura.service.DataConverter;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private BookRepository bookRepository;
    private AuthorRepository authorRepository;
    private static final String URL = "https://gutendex.com/books/";
    Scanner scanner = new Scanner(System.in);

    public Main(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public void displayMenu() {
        String menu = """
               \n----------------------------
                        LITERALURA
               ----------------------------
               
               1 - Carregar livros
               2 - Listar livros
               3 - Listar autores
               0 - Sair
               
               Escolha uma opção:\s""";

        int option = -1;

        while (option != 0) {
            System.out.print(menu);
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1:
                    loadBook();
                    break;
                case 2:
                    listAllBooks();
                    break;
                case 3:
                    listAllAuthors();
                    break;
                case 0:
                    System.out.println();
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }

    public void loadBook() {
        System.out.println("\n----------------------------\n");
        System.out.print("Digite o nome do livro para buscar: ");
        String searchTerm = scanner.nextLine().trim();
        String query = "?search=" + URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
        System.out.println("\nBuscando \"" + searchTerm + "\"...\n");

        var apiClient = new ApiClient();
        String json = apiClient.getData(URL + query);

        var converter = new DataConverter();
        List<BookData> books = converter.getResults(json, BookData.class);

        if (books.isEmpty()) {
            System.out.println("Nenhum resultado encontrado!");
            return;
        }

        try {
            System.out.println(books.get(0));
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            System.out.println("A sua busca retornou um livro com dados incompletos.\nVerifique o nome ou tente outro livro.");
            return;
        }

        String confirmation;

        do {
            System.out.print("Deseja adicionar este livro? (S/N) ");
            confirmation = scanner.nextLine().trim().toUpperCase();

            if (confirmation.equals("S")) {
                AuthorData authorData = books.get(0).authors().get(0);
                Optional<Author> foundAuthor = authorRepository.findByName(authorData.name());
                Author author = foundAuthor.orElseGet(() -> new Author(authorData));

                Book book = new Book(books.get(0));
                book.setAuthor(author);
                authorRepository.save(author);
                System.out.println("Livro adicionado com sucesso!");
            } else if (confirmation.equals("N")) {
                System.out.println("Operação cancelada!");
            } else {
                System.out.println("Resposta inválida! Por favor, digite S ou N.");
            }
        } while (!confirmation.equals("S") && !confirmation.equals("N"));
    }

    private void listAllBooks() {
        List<Book> books = bookRepository.findAll();

        if (books.isEmpty()) {
            System.out.println("\nNenhum livro cadastrado!");
        } else {
            System.out.println("\nTotal de livros: " + books.size());
            books.forEach(System.out::println);
        }
    }

    private void listAllAuthors() {
        List<Author> authors = authorRepository.findAll();

        if (authors.isEmpty()) {
            System.out.println("\nNenhum autor cadastrado!");
        } else {
            System.out.println("\nTotal de autores: " + authors.size());
            authors.forEach(System.out::println);
        }
    }
}
