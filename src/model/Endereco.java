package model;

public record Endereco(
        String cep,
        String logradouro,
        String complemento,
        String bairro,
        String localidade,
        String uf
) {
    @Override
    public String toString() {
        return """
                📍 Endereço encontrado:
                -------------------------
                🏙️ Cidade: %s - %s
                🏘️ Bairro: %s
                📬 Logradouro: %s
                🧩 Complemento: %s
                📦 CEP: %s
                -------------------------
                """.formatted(localidade, uf, bairro, logradouro, complemento, cep);
    }
}
