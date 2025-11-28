# 📚 Biblioteca Digital — Projeto Java (DDD + MVC + Strategy)

Um projeto acadêmico desenvolvido em **Java + Maven**, organizado com boas práticas de arquitetura, seguindo:

- **DDD (Domain-Driven Design)**
- **Arquitetura MVC organizada por camadas**
- **Persistência simples em JSON**
- **Padrão de Projeto: Strategy Pattern**

O objetivo é demonstrar como estruturar um sistema limpo, modular e extensível.

---

## 🚀 Tecnologias Utilizadas

- **Java 21+**
- **Maven**
- **Jackson Databind (JSON)**
- **Arquitetura DDD**
- **Padrões de Projeto (Strategy)**
- **Console Application (CLI)**

---

## 🏗️ Arquitetura do Projeto

O projeto segue uma separação clara em camadas:

```
┌──────────────────────────────┐
│   Interface Adapters Layer    │  → Controllers, View, Strategies
└───────────────▲──────────────┘
                │
┌───────────────┴──────────────┐
│     Application Layer          │  → Application Services
└───────────────▲──────────────┘
                │
┌───────────────┴──────────────┐
│        Domain Layer            │  → Entities, VOs, Repositories
└───────────────▲──────────────┘
                │
┌───────────────┴──────────────┐
│    Infrastructure Layer        │  → Persistência JSON
└──────────────────────────────┘
```

---

## 📂 Estrutura de Pastas

```
br/com/biblioteca
├── application
│   └── services
├── domain
│   ├── entities
│   ├── repositories
│   ├── services
│   └── valueobjects
├── infrastructure
│   ├── persistence
│   └── repositories
├── interfaceadapters
│   ├── controllers
│   ├── strategy
│   └── views
└── Main.java
```

---

## 🎯 Funcionalidades

✔ Cadastrar livros
✔ Cadastrar usuários
✔ Cadastrar empréstimos
✔ Listar livros utilizando **Strategy Pattern**
✔ Persistência simples em arquivos JSON
✔ Interface em modo texto (console)

---

## 🧠 Padrão de Projeto Implementado: Strategy Pattern

O Strategy foi aplicado para permitir múltiplas formas de listagem de livros **sem alterar o código existente**.

### 📌 Interface

```java
public interface BookListingStrategy {
    List<Livro> listar(List<Livro> livros);
}
```

### 📌 Estratégias disponíveis

- **ListarPorTituloStrategy** — ordena por título
- **ListarSomenteDisponiveisStrategy** — filtra apenas livros disponíveis

### 📌 Uso no Controller

```java
public List<Livro> listarLivros(BookListingStrategy strategy) {
    return strategy.listar(livroService.listar());
}
```

---

## 🧪 Exemplo de Execução (Main)

```java
public class Main {
    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        view.iniciar();
    }
}
```

---

## 📦 Instalação e Execução

### 1) Clonar o projeto

```bash
git clone https://github.com/LuanAlvesCamargo/Desenvolvimento-de-Aplicacao-com-DDD-MVC-Design-Pattern
```

### 2) Entrar na pasta

```bash
cd biblioteca-ddd
```

### 3) Executar com Maven

```bash
mvn clean package
mvn exec:java -Dexec.mainClass="br.com.biblioteca.Main"
```

Ou rodar pelo **IntelliJ IDEA**.

---

## 📜 Como foi criado o projeto

Comando utilizado:

```bash
mvn archetype:generate \
  -DgroupId=br.com.biblioteca \
  -DartifactId=biblioteca-ddd \
  -DarchetypeArtifactId=maven-archetype-quickstart \
  -DinteractiveMode=false
```

---

## 📘 Conclusão

Este projeto demonstra:

✔ Aplicação real de **DDD**
✔ Separação clara de responsabilidades com **MVC**
✔ Flexibilidade com **Strategy Pattern**
✔ Persistência simples e transparente com **JSON**
✔ Código limpo, modular e fácil de manter

Ideal para estudos de arquitetura Java, padrões de projeto e boas práticas.

---

## 👨‍💻 Autor

**Luan Camargo**

---

## ⭐ Contribua!

Se este projeto foi útil:

- Dê uma estrela ⭐ no GitHub
- Contribua com melhorias

## 🏷️ Badges

![Java](https://img.shields.io/badge/Java-21%2B-orange)
![Maven](https://img.shields.io/badge/Maven-Build-brightgreen)
![License](https://img.shields.io/badge/License-MIT-blue)
![Version](https://img.shields.io/badge/Version-1.0.0-blueviolet)

## 🖼️ Prints da Aplicação

_Adicione aqui prints do console, menus, listagem de livros ou diretórios do projeto._

Exemplo de placeholder:

```
📚 Biblioteca Digital - Menu Inicial
1) Cadastrar Livro
2) Cadastrar Usuário
3) Realizar Empréstimo
4) Listar Livros (Strategy)
5) Sair
```

## 📊 Diagramas (Mermaid)

### 🔹 Arquitetura Geral (DDD + MVC)

```mermaid
graph TD
    A[Interface Adapters] --> B[Application Layer]
    B --> C[Domain Layer]
    C --> D[Infrastructure Layer]
```

### 🔹 Strategy Pattern

```mermaid
classDiagram
    class BookListingStrategy {
        <<interface>>
        +listar(List~Livro~) List~Livro~
    }

    class ListarPorTituloStrategy {
        +listar(List~Livro~) List~Livro~
    }

    class ListarSomenteDisponiveisStrategy {
        +listar(List~Livro~) List~Livro~
    }

    BookListingStrategy <|.. ListarPorTituloStrategy
    BookListingStrategy <|.. ListarSomenteDisponiveisStrategy
```

### 🔹 Diagrama de Entidades do Domínio

```mermaid
classDiagram
    class Livro {
        -String id
        -String titulo
        -String autor
        -boolean disponivel
        +emprestar()
        +devolver()
    }

    class Usuario {
        -String id
        -String nome
        -Email email
    }

    class Emprestimo {
        -String id
        -String livroId
        -String usuarioId
        -boolean ativo
    }
```

## 🤝 Como Contribuir

Contribuições são bem-vindas! Para contribuir:

1. Faça um **fork** do projeto.
2. Crie uma **branch** com sua feature ou correção:

   ```bash
   git checkout -b minha-feature
   ```

3. Faça o commit das alterações:

   ```bash
   git commit -m "Adiciona nova funcionalidade X"
   ```

4. Envie a branch:

   ```bash
   git push origin minha-feature
   ```

5. Abra um **Pull Request**.

Sinta-se à vontade para adicionar melhorias, novos padrões, diagramas, testes ou documenta
