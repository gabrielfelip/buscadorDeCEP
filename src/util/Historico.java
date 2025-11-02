package util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import model.Endereco;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Historico {
    private static final Path caminho = Path.of("historico.json");
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void adicionar(Endereco endereco) throws IOException {
        List<Map<String, Object>> historico = new ArrayList<>();

        // Lê o histórico existente, se houver
        if (Files.exists(caminho)) {
            String conteudo = Files.readString(caminho);
            if (!conteudo.isBlank()) {
                Type listType = new TypeToken<List<Map<String, Object>>>() {}.getType();
                historico = gson.fromJson(conteudo, listType);
            }
        }

        // Cria o novo registro
        Map<String, Object> registro = Map.of(
                "cep", endereco.cep(),
                "logradouro", endereco.logradouro(),
                "complemento", endereco.complemento(),
                "bairro", endereco.bairro(),
                "cidade", endereco.localidade(),
                "uf", endereco.uf(),
                "dataConsulta", LocalDateTime.now().toString()
        );

        historico.add(registro);

        // Salva o histórico atualizado
        try (FileWriter writer = new FileWriter(caminho.toFile())) {
            gson.toJson(historico, writer);
        }

        System.out.println("🗂️ Histórico atualizado em 'historico.json'");
    }
}
