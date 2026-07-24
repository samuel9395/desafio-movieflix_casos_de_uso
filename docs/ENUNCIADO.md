![](images/image1.png)
# Desafio MovieFlix — Casos de Uso

Implemente as funcionalidades necessárias para que os testes do projeto abaixo passem.

---

## Protótipos de tela

[Figma — MovieFlix front listagem](https://www.figma.com/file/6JQVnxKgKtVHLleSBBgRin/MovieFlix-front-listagem)

---

## Modelo conceitual

![Modelo conceitual](images/image2.png)

### Entidades

| Entidade | Atributos |
|----------|-----------|
| **User** | id, name, email, password |
| **Role** | id, authority |
| **Movie** | id, title, subTitle, year, imgUrl, synopsis |
| **Genre** | id, name |
| **Review** | id, text |

### Relacionamentos

- `User` possui `1..*` → `Role`
- `User` possui `1` → `*` `Review`
- `Review` pertence a `*` → `1` `Movie`
- `Movie` pertence a `*` → `1` `Genre`

---

## Casos de uso

### UC-01 — Listar filmes

**Fluxo principal:**

1. **[OUT]** O sistema apresenta uma listagem dos nomes de todos os gêneros, bem como uma listagem paginada com título, subtítulo, ano e imagem dos filmes, ordenada alfabeticamente por título.
2. **[IN]** O usuário visitante ou membro seleciona, opcionalmente, um gênero.
3. **[OUT]** O sistema apresenta a listagem atualizada, restringindo somente ao gênero selecionado.

---

### UC-02 — Visualizar detalhes do filme

**Fluxo principal:**

1. **[IN]** O usuário visitante ou membro seleciona um filme.
2. **[OUT]** O sistema informa título, subtítulo, ano, imagem e sinopse do filme, e também uma listagem dos textos das avaliações daquele filme juntamente com o nome do usuário que fez cada avaliação.
3. **[IN]** O usuário membro informa, opcionalmente, um texto para avaliação do filme.
4. **[OUT]** O sistema apresenta os dados atualizados, já aparecendo também a avaliação feita pelo usuário.

**Fluxos de exceção:**

#### Exceção 3.1 — Texto vazio

> **3.1.1.** O sistema apresenta uma mensagem de que não é permitido texto vazio na avaliação.

---

## Critério de aprovação

> **Mínimo para aprovação: 12 / 15**
