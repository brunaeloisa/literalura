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
import java.util.*;

public class Main {
    private BookRepository bookRepository;
    private AuthorRepository authorRepository;
    private static final String URL = "https://gutendex.com/books/";
    private Scanner scanner = new Scanner(System.in);

    public Main(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    public void displayMenu() {
        String menu = """
               \n--------------------------------
                          LITERALURA
               --------------------------------
               
               1 - Cadastrar livro
               2 - Listar livros cadastrados
               3 - Listar autores cadastrados
               4 - Buscar livro pelo título
               5 - Buscar autor pelo nome
               6 - Filtrar livros por idioma
               7 - Filtrar autores por ano
               8 - Exibir Top 5 livros
               0 - Sair
               
               Escolha uma opção:\s""";

        int option = -1;

        while (option != 0) {
            System.out.print(menu);

            try {
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                option = -1;
            }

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
                case 4:
                    searchBookByTitle();
                    break;
                case 5:
                    searchAuthorByName();
                    break;
                case 6:
                    searchBooksByLanguage();
                    break;
                case 7:
                    searchAuthorsByYear();
                    break;
                case 8:
                    getTop5Books();
                    break;
                case 0:
                    System.out.println();
                    break;
                default:
                    System.out.println("Opção inválida! Digite um número de 0 a 8.");
            }
        }
    }

    public void loadBook() {
        System.out.println("\n--------------------------------\n");
        System.out.print("Digite o nome do livro para adicionar: ");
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

        Boolean bookExists = bookRepository.existsByTitle(books.get(0).title());

        if (bookExists) {
            System.out.println("Livro já cadastrado!");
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
            books.stream()
                    .sorted(Comparator.comparing(Book::getTitle))
                    .forEach(System.out::println);
        }
    }

    private void listAllAuthors() {
        List<Author> authors = authorRepository.findAll();

        if (authors.isEmpty()) {
            System.out.println("\nNenhum autor cadastrado!");
        } else {
            System.out.println("\nTotal de autores: " + authors.size());
            authors.stream()
                    .sorted(Comparator.comparing(Author::getName))
                    .forEach(System.out::println);
        }
    }

    private void searchBookByTitle() {
        System.out.println("\n--------------------------------\n");
        System.out.print("Digite o nome do livro para buscar: ");
        String bookTitle = scanner.nextLine().trim();
        Optional<Book> foundBook = bookRepository.findByTitleContainingIgnoreCase(bookTitle);

        if (foundBook.isEmpty()) {
            System.out.println("\nNenhum livro cadastrado com esse nome!");
        } else {
            System.out.println(foundBook.get());
        }
    }

    private void searchAuthorByName() {
        System.out.println("\n--------------------------------\n");
        System.out.print("Digite o nome do autor para buscar: ");
        String authorName = scanner.nextLine().trim();
        Optional<Author> foundAuthor = authorRepository.findByNameContainingIgnoreCase(authorName);

        if (!foundAuthor.isPresent()) {
            System.out.println("\nNenhum autor cadastrado com esse nome!");
        } else {
            System.out.println(foundAuthor.get());
        }
    }

    private void searchBooksByLanguage() {
        System.out.print("""
                
                --------------------------------
                
                Insira o código do idioma para buscar:

                Ex:  pt- português   en- inglês
                     es- espanhol    fr- francês
                     it- italiano    ge- alemão
                """);

        String language = "";

        while (language.length() != 2) {
            language = scanner.nextLine().trim();

            if (language.length() != 2) {
                System.out.println("Resposta inválida! O código deve conter 2 caracteres.");
                System.out.print("\nTente novamente: ");
            }
        }

        List<Book> books = bookRepository.findByLanguageIgnoreCase(language);

        if (books.isEmpty()) {
            System.out.println("\nNenhum livro cadastrado para esse idioma!");
        } else {
            books.forEach(System.out::println);
        }
    }

    private void searchAuthorsByYear() {
        System.out.println("\n--------------------------------");
        int year = -1;

        while (year == -1) {
            System.out.print("\nDigite o ano que deseja buscar: ");
            try {
                year = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida! Digite apenas números.\n");
            }
            scanner.nextLine();
        }

        List<Author> authors = authorRepository.findAuthorsByYear(year);

        if (authors.isEmpty()) {
            System.out.println("\nNenhum autor cadastrado para esse ano!");
        } else {
            authors.forEach(System.out::println);
        }
    }

    private void getTop5Books() {
        System.out.println("\n--------------------------------\n");
        System.out.println("TOP 5 LIVROS MAIS POPULARES\n");
        List<Book> books = bookRepository.findTop5ByOrderByDownloadsDesc();

        for (int i = 0; i < 5; i++) {
            System.out.printf("%d- ", i+1);

            if (i < books.size()) {
                Book b = books.get(i);
                System.out.printf("%s / Autor: %s / %d downloads",
                        b.getTitle(), b.getAuthor().getName(), b.getDownloads());
            }

            System.out.println();
        }

        if (books.isEmpty()) {
            System.out.println("\nNenhum livro cadastrado!");
        }
    }
}