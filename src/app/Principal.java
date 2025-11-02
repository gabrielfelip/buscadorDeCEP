package app;

import model.Endereco;
import service.ConsultaCep;
import util.Historico;

import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConsultaCep consultaCep = new ConsultaCep();
        Historico historico = new Historico();

        System.out.println("🔎 Bem-vindo ao Consultor de CEPs!");
        System.out.print("Digite um ou mais CEPs (separados por vírgula): ");
        String entrada = leitura.nextLine().trim();

        if (entrada.isEmpty()) {
            System.out.println("❌ Nenhum CEP informado. Encerrando o programa.");
            return;
        }

        String[] ceps = entrada.replaceAll("\\s+", "").split(",");

        for (String cep : ceps) {
            try {
                System.out.println("\n🔍 Consultando CEP " + cep + "...");
                Endereco endereco = consultaCep.buscaEndereco(cep);
                System.out.println(endereco);

                // Apenas atualiza o historico.json
                historico.adicionar(endereco);

            } catch (RuntimeException | IOException e) {
                System.out.println("⚠️ Erro ao consultar o CEP " + cep + ": " + e.getMessage());
            }
        }

        System.out.println("\n✅ Consulta finalizada. Obrigado por usar o programa!");
        leitura.close();
    }
}
