# 🏥 API de Beneficiários — Ekan

API REST desenvolvida em Java com Spring Boot para gerenciamento de beneficiários de um plano de saúde.

---

## 🚀 Tecnologias Utilizadas

| Tecnologia | Versão | Finalidade |
|---|---|---|
| Java | 17 | Linguagem principal |
| Spring Boot | 3.5.11 | Framework principal |
| Spring Data JPA | — | Persistência de dados |
| Spring Validation | — | Validação de entrada |
| H2 Database | — | Banco de dados embarcado (in-memory) |
| Lombok | — | Redução de código boilerplate |
| SpringDoc OpenAPI | 2.8.16 | Documentação Swagger |
| Maven | — | Gerenciamento de dependências |

---

## 🏗️ Arquitetura

O projeto segue o padrão **MVC em camadas**, com separação clara de responsabilidades:

```
com.ekan.beneficiarios/
│
├── api/
│   ├── controller/     → Endpoints REST (interface + implementação)
│   ├── dto/
│   │   ├── in/         → Objetos de entrada (CreateRequest, UpdateRequest)
│   │   └── out/        → Objetos de saída (Response)
│   └── mapper/         → Conversão entre domínio e DTOs
│
├── config/             → Configurações (Swagger/OpenAPI)
├── domain/             → Entidades JPA (Beneficiario, Documento)
├── exception/          → Exceções customizadas
├── handler/            → Tratamento global de exceções + ErrorApiResponse
├── repository/         → Interfaces Spring Data JPA
└── service/            → Regras de negócio
```

### Decisões de Design

- **Interface `BeneficiarioAPI`**: separação entre contrato (anotações Swagger + mapeamentos HTTP) e implementação (`BeneficiarioController`), seguindo o princípio de segregação de interfaces.
- **Domínio rico**: a entidade `Beneficiario` encapsula suas próprias regras de negócio com métodos como `adicionarDocumento()` e `existeDocumento()`, protegendo a consistência dos dados.
- **Tratamento de exceções centralizado**: `GlobalExceptionHandler` com `@RestControllerAdvice` padroniza todas as respostas de erro da API.

---

## 📋 Endpoints

| Método | Endpoint | Descrição | Status |
|---|---|---|---|
| `POST` | `/v1/beneficiario/cadastrarBeneficiario` | Cadastra beneficiário com documentos | `201` |
| `GET` | `/v1/beneficiario/exibirTodosBeneficiarios` | Lista todos os beneficiários | `200` |
| `GET` | `/v1/beneficiario/exibirDocumentosBeneficiario/{id}` | Lista documentos de um beneficiário | `200` |
| `PATCH` | `/v1/beneficiario/atualizarCadastroBeneficiario/{id}` | Atualiza dados cadastrais | `204` |
| `DELETE` | `/v1/beneficiario/deletarBeneficiario/{id}` | Remove beneficiário e documentos | `204` |

---

## ▶️ Como executar

### Pré-requisitos

- Java 17+
- Maven 3.8+

### Passos

**1. Clone o repositório:**
```bash
git clone https://github.com/pricardo91/beneficiarios.git
cd beneficiarios
```

**2. Execute o build:**
```bash
./mvnw clean install
```

**3. Suba a aplicação:**
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

---

## 📖 Documentação

Após subir a aplicação, acesse:

- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **H2 Console**: http://localhost:8080/h2-console

### Configurações do H2 Console

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:beneficiariodb` |
| User Name | `sa` |
| Password | *(vazio)* |

---

## 📦 Exemplo de uso

### Cadastrar beneficiário

```bash
POST /v1/beneficiario/cadastrarBeneficiario
Content-Type: application/json

{
  "nome": "Ricardo Silva",
  "telefone": "11982971929",
  "dataNascimento": "1990-01-15",
  "documentos": [
    {
      "tipoDocumento": "CPF",
      "descricao": "588.957.545-73"
    },
    {
      "tipoDocumento": "RG",
      "descricao": "48.017.898-7"
    }
  ]
}
```

### Resposta de erro padrão

```json
{
  "timestamp": "07-03-2026 18:06:42",
  "status": 404,
  "error": "Not Found",
  "message": "Beneficiário não encontrado com o ID: f045aa1a-...",
  "description": "Por favor, insira um ID de Beneficiario existente!",
  "path": "GET: /v1/beneficiario/exibirDocumentosBeneficiario/f045aa1a-..."
}
```

---

## 👨‍💻 Autor

**Ricardo Silva**  
[LinkedIn](https://www.linkedin.com/in/pricardosribeiro/) • pricardo.sribeiro@gmail.com