package service;

import com.google.gson.Gson;
import model.Endereco;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaCep {

    public Endereco buscaEndereco(String cep) {
        if (!cep.matches("\\d{8}")) {
            throw new IllegalArgumentException("❌ CEP inválido! Deve conter 8 dígitos numéricos.");
        }

        URI uri = URI.create("https://viacep.com.br/ws/" + cep + "/json/");

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder().uri(uri).build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.body().contains("\"erro\"")) {
                throw new RuntimeException("❌ CEP não encontrado na base do ViaCEP.");
            }

            return new Gson().fromJson(response.body(), Endereco.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("❌ Erro ao consultar o serviço ViaCEP.");
        }
    }
}
