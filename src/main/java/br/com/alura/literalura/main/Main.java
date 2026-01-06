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
        String menu = """
               \n----------------------------
                        LITERALURA
               ----------------------------
               
               1 - Carregar livros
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
            System.out.println("A sua busca retornou um livro com dados incompletos. Verifique o nome ou tente outro livro.");
            return;
        }

        String confirmation = "";

        do {
            System.out.print("Deseja adicionar esse livro? (S/N) ");
            confirmation = scanner.nextLine().trim().toUpperCase();

            if (confirmation.equals("S")) {
                System.out.println("Livro adicionado com sucesso!");
            } else if (confirmation.equals("N")) {
                System.out.println("Operação cancelada!");
            } else {
                System.out.println("Resposta inválida! Por favor, digite S ou N.");
            }
        } while (!confirmation.equals("S") && !confirmation.equals("N"));
    }
}
