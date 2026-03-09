package com.daniel;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o CEP: ");
        String cep = scanner.nextLine();

        Thread thread = new Thread(() -> {

            try {

                HttpClient client = HttpClient.newHttpClient();

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                        .GET()
                        .build();

                HttpResponse<String> response =
                        client.send(request, HttpResponse.BodyHandlers.ofString());

                Gson gson = new Gson();
                Endereco endereco =
                        gson.fromJson(response.body(), Endereco.class);

                System.out.println("\n\nResultado:");
                System.out.println("Logradouro: " + endereco.logradouro);
                System.out.println("Bairro: " + endereco.bairro);
                System.out.println("Cidade: " + endereco.localidade);
                System.out.println("UF: " + endereco.uf);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        thread.start();

        while (thread.isAlive()) {
            System.out.print(".");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        scanner.close();
    }
}