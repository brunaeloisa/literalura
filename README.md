# LiterAlura

![Badge do Challenge Literalura](./badge-literalura.png)

LiterAlura é uma aplicação de linha de comando desenvolvida em Java que funciona como um catálogo de livros, permitindo cadastrar, armazenar e consultar livros e autores, utilizando dados da API [Gutendex](https://gutendex.com/) e banco de dados PostgreSQL. Este projeto foi desenvolvido como parte do programa ONE - Oracle Next Education, com o objetivo de consolidar conhecimentos em Java e Spring Boot.

## Conceitos explorados

- Framework Spring Boot;
- Consumo de API REST;
- Manipulação de dados JSON com `Jackson`;
- Banco de dados relacional;
- Persistência de dados com Spring Data JPA;
- Programação funcional (Lambdas e Streams).

## Funcionalidades

1. **Cadastrar livro:** faz uma busca na API Gutendex e retorna o primeiro resultado. Após a confirmação do usuário, o livro e o seu respectivo autor serão adicionados ao banco de dados local;
2. **Listar livros cadastrados**: lista todos os livros cadastrados no banco de dados;
3. **Listar autores cadastrados**: lista todos os autores que possuem livros cadastrados;
4. **Buscar livro pelo título**: busca um livro cadastrado a partir de um trecho do título;
5. **Buscar autor pelo nome**: busca um autor cadastrado a partir de um trecho do nome;
6. **Filtrar livros por idioma**: busca livros em um determinado idioma a partir do código ISO 639-1;
7. **Filtrar autores por ano**: buscar todos os autores vivos em um determinado ano;
8. **Exibir Top 5 livros**: exibir os 5 livros mais populares cadastrados

## Instalação e Execução

1. Clone o repositório.

    ```bash
    git clone https://github.com/brunaeloisa/literalura.git
    ```

2. Crie um banco de dados PostgreSQL.

3. Abra a pasta do projeto na IDE de sua preferência.

4. Configure o banco de dados criando variáveis de ambiente `DB_HOST`, `DB_NAME`, `DB_USER` e `DB_PASSWORD` ou substituindo as informações diretamente no arquivo `src/main/resources/application.properties`, como mostrado abaixo.
    
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost/literalura_db
    spring.datasource.username=postgres
    spring.datasource.password=sua-senha-aqui
    ```

5. Execute a classe `LiteraluraApplication.java`.