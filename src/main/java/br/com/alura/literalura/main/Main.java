package br.com.alura.literalura.main;

import br.com.alura.literalura.model.BookData;
import br.com.alura.literalura.service.ApiClient;
import br.com.alura.literalura.service.DataConverter;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String URL = "https://gutendex.com/books/";
    Scanner scanner = new Scanner(System.in);

    public void displayMenu() {
        System.out.println("\n----------------------------");
        System.out.println("         LITERALURA         ");
        System.out.println("----------------------------\n");

        loadBook();
    }

    public void loadBook() {
        System.out.print("Digite o nome do livro para buscar: ");
        String searchTerm = scanner.nextLine().trim();
        String query = "?search=" + URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
        System.out.println(query);

        var apiClient = new ApiClient();
        String json = apiClient.getData(URL + query);

        System.out.println("Resposta: " + json);

        var converter = new DataConverter();
        List<BookData> books = converter.getResults(json, BookData.class);

        if (books.isEmpty()) {
            System.out.println("\nNenhum resultado encontrado!");
        } else {
            System.out.println(books.get(0));
        }
    }
}
