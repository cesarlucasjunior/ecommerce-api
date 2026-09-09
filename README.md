# ecommerce-api

API REST de e-commerce em Spring Boot: catálogo de produtos, clientes, pedidos e pagamentos.
Modelagem relacional completa (herança de pagamento, chave composta em item de pedido),
DTOs, validação com regras de negócio (CPF/CNPJ), paginação, tratamento centralizado de erros
e envio de e-mail de confirmação de pedido.

**Stack:** Java 8 · Spring Boot 2.1 · Spring Data JPA · Bean Validation · MySQL / H2 · JavaMail · Maven

## Domínio

```
Categoria * ── * Produto
Estado 1 ── * Cidade 1 ── * Endereco * ── 1 Cliente
Cliente 1 ── * Pedido 1 ── 1 Pagamento           (PagamentoComBoleto | PagamentoComCartao)
Pedido  1 ── * ItemPedido * ── 1 Produto          (PK composta: pedido + produto)
```

- `Pagamento` é abstrato com herança *single table*; a desserialização polimórfica é
  configurada em `JacksonConfig`.
- Ao criar um pedido, o pagamento e as datas são preenchidos automaticamente e um e-mail de
  confirmação é enviado (template Thymeleaf).

## Endpoints

| Recurso | Operações |
| --- | --- |
| `/categorias` | `GET` (lista), `GET /page` (paginado), `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `/produtos` | `GET /{id}`, `GET` (paginado, filtro por `nome` e `categorias`) |
| `/clientes` | `GET` (lista), `GET /page`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| `/pedidos` | `GET /{id}`, `POST` (cria o pedido + pagamento + e-mail) |

Paginação: `?page=0&linesPerPage=24&orderBy=nome&direction=ASC`.

Erros de validação e de negócio retornam um corpo padronizado (`StandartError` /
`ValidationError`) via `ResourceExceptionHandler` (`@ControllerAdvice`).

## Perfis

| Perfil | Banco | Seed | E-mail |
| --- | --- | --- | --- |
| `dev` | MySQL local (console H2 habilitado) | sim (`DBService`) | SMTP |
| `test` | configurável | sim | mock (log) |
| `prod` | MySQL via variáveis de ambiente | não | SMTP |

## Configuração

Toda credencial vem de variável de ambiente (com defaults de desenvolvimento):

| Variável | Uso |
| --- | --- |
| `SPRING_PROFILE` | perfil ativo (`dev` por padrão) |
| `SPRING_DATASOURCE_URL` / `_USERNAME` / `_PASSWORD` | conexão do banco |
| `MAIL_HOST` / `MAIL_USERNAME` / `MAIL_PASSWORD` | envio de e-mail (perfil `dev`/`prod`) |
| `MAIL_SENDER` / `MAIL_RECIPIENT` | remetente/destinatário padrão |

## Como rodar

Pré-requisitos: JDK 8+ e MySQL (ou ajuste a URL para outro banco).

```bash
# cria o schema e popula dados de exemplo (ddl-auto=create + DBService)
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`. Console H2 em `/h2-console`.

## Testes

```bash
./mvnw test
```

## Sobre

Projeto baseado no *Curso de Java Completo* (Nélio Alves). Aqui a configuração de deploy do
Heroku foi removida, as credenciais foram externalizadas para variáveis de ambiente e o
pacote/artefato foi renomeado de `cursomc` para `ecommerce-api`.
