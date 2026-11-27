# CineCatálogo - Catálogo de filmes e séries com IA

Sistema web para cadastrar filmes e séries, gêneros, usuários e avaliações. Uma inteligência artificial, integrada pelo **Spring AI**, recomenda títulos do próprio catálogo com base no histórico de cada usuário.

**Tecnologias:** Java 17, Spring Boot 4, Spring MVC, Thymeleaf, Spring Data JPA, Spring AI (OpenRouter ou Gemini) e banco H2.

---

## Funcionalidades

### Cadastros (CRUD)
| Tela | O que faz |
|---|---|
| Filmes e séries | Cadastrar, editar, excluir e pesquisar por nome, gênero e tipo (filme ou série) |
| Gêneros | Cadastrar, editar e excluir gêneros |
| Usuários | Cadastrar, editar, excluir e ver o histórico de cada usuário |
| Avaliações | Nota de 1 a 5 e comentário de um usuário sobre um título |

### Funcionalidades com IA (Spring AI)
| Funcionalidade | Onde | Como funciona |
|---|---|---|
| **Assistente do catálogo** | Menu *Assistente IA* | Responde perguntas livres, como *"Quais filmes do catálogo são parecidos com Interestelar?"*. Só cita títulos cadastrados e pode considerar o histórico de um usuário. |
| **Recomendações pelo histórico** | *Assistente IA* ou página do usuário | Analisa as avaliações do usuário e recomenda títulos do catálogo que ele ainda não conhece, explicando o motivo. |
| **Títulos parecidos** | Página de cada filme ou série | A IA escolhe no catálogo os títulos mais parecidos com o que está aberto. |

As recomendações usam saída estruturada do Spring AI (`.entity(...)`): a IA devolve uma lista de títulos com o motivo, e o sistema só mostra os que existem no banco.

---

## Telas

| Início | Filmes e séries |
|---|---|
| ![Início](docs/mockups/01-inicio.jpg) | ![Filmes e séries](docs/mockups/02-filmes-e-series.jpg) |
| **Filtro por gênero** | **Página do título** |
| ![Filtro por gênero](docs/mockups/03-filtro-por-genero.jpg) | ![Página do título](docs/mockups/04-detalhe-do-titulo.jpg) |
| **Cadastro de título** | **Assistente IA** |
| ![Cadastro de título](docs/mockups/05-cadastro-de-titulo.jpg) | ![Assistente IA](docs/mockups/06-assistente-ia.jpg) |

**No celular**

![Telas no celular](docs/mockups/07-celular.jpg)

---

## Banco de dados

```mermaid
erDiagram
    GENERO {
        BIGINT id PK
        VARCHAR nome UK
    }
    TITULO {
        BIGINT id PK
        VARCHAR nome
        VARCHAR tipo
        INT ano_lancamento
        VARCHAR direcao
        VARCHAR sinopse
        VARCHAR poster_url
        VARCHAR fundo_url
    }
    TITULO_GENERO {
        BIGINT titulo_id FK
        BIGINT genero_id FK
    }
    USUARIO {
        BIGINT id PK
        VARCHAR nome
        VARCHAR email UK
    }
    AVALIACAO {
        BIGINT id PK
        BIGINT usuario_id FK
        BIGINT titulo_id FK
        INT nota
        VARCHAR comentario
        DATE data
    }

    TITULO ||--o{ TITULO_GENERO : ""
    GENERO ||--o{ TITULO_GENERO : ""
    USUARIO ||--o{ AVALIACAO : "avalia"
    TITULO ||--o{ AVALIACAO : "recebe"
```

O banco é o H2, que roda junto com a aplicação. As tabelas são criadas pelo Hibernate e, ao iniciar, o sistema cadastra alguns gêneros, títulos, usuários e avaliações de exemplo. As tabelas podem ser consultadas em `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:catalogo`, usuário `sa`, sem senha).

---

## Imagens dos títulos

As capas ficam em `src/main/resources/static/img/capas` e as imagens de fundo em `src/main/resources/static/img/fundos`. O arquivo tem o nome do título em minúsculas, sem acentos e com hífens no lugar dos espaços (`.jpg`, `.png` ou `.webp`). Exemplo: *O Poderoso Chefão* → `o-poderoso-chefao.jpg`.

Ao iniciar, os títulos de exemplo recebem a imagem que estiver nessas pastas. Se o título não tiver imagem de fundo, o banner usa a própria capa ampliada e desfocada. Títulos sem capa aparecem com um cartaz colorido. No cadastro de um título também dá para informar o caminho da imagem (ex.: `/img/capas/duna.jpg`) ou um endereço da internet.

---

## Estrutura do projeto

```
src/main/java/br/edu/univille/poo/catalogo/
├── controller/   → telas e rotas (usam apenas os services)
├── service/      → regras de negócio e integração com a IA (IAService)
├── repository/   → acesso ao banco (Spring Data JPA)
├── model/        → entidades: Genero, Titulo, Usuario, Avaliacao
├── dto/          → objetos da resposta da IA
└── config/       → dados de exemplo
src/main/resources/
├── templates/    → páginas Thymeleaf
└── static/       → CSS, JavaScript e imagens (img/capas e img/fundos)
```
