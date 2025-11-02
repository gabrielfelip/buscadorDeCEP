# Consultor de CEPs

🔎 Aplicação Java para consultar endereços a partir de CEPs e salvar um histórico das consultas em um arquivo JSON.

---

## 🛠 Tecnologias Utilizadas

- Java 21+
- HTTP Client nativo do Java (`java.net.http`)
- Gson (para manipulação de JSON)
- IDEs recomendadas: IntelliJ IDEA, Eclipse, NetBeans

---


---

## 🚀 Funcionalidades

1. Solicita ao usuário que informe um ou mais CEPs.
2. Consulta a API ViaCEP para obter os dados do endereço correspondente.
3. Exibe o endereço no terminal de forma amigável.
4. Salva o histórico de todas as consultas em `historico.json`:
    - CEP
    - Logradouro
    - Complemento
    - Bairro
    - Cidade
    - UF
    - Data e hora da consulta
   
---

## 🔍 Para consultar mais de um CEP de uma vez
- Separe os CEPs por vírgulas ao informar no terminal.
- Exemplo: `01001000, 20040020, 30130`

## ⚡ Exemplo de saida no terminal

```🔍 Consultando CEP 12222000...
📍 Endereço encontrado:
-------------------------
🏙️ Cidade: São Paulo - SP
🏘️ Bairro: Vila nova
📬 Logradouro: José Silva
🧩 Complemento: apto 101 
📦 CEP: 12222-222
-------------------------
🗂️ Histórico atualizado em 'historico.json'

```
## 📄 Exemplo de conteúdo do arquivo `historico.json`

```json
[
  {
    "cep": "12222-222",
    "logradouro": "José Silva",
    "complemento": "apto 101",
    "bairro": "Bairro novo ",
    "localidade": "São Paulo",
    "uf": "SP",
    "dataConsulta": "2024-06-15T14:30:00"
  }
]
```


