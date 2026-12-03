# Plataforma de Streaming de Áudio

**Repositório GitHub:** (https://github.com/Raphael-O1/ProjetoIndividualJava)

Sistema desenvolvido em **Java** integrado ao banco de dados **MySQL** utilizando **Spring JdbcTemplate**, aplicando os pilares da Programação Orientada a Objetos (**Abstração, Encapsulamento, Herança e Polimorfismo**) e gerenciamento via interface de linha de comando (**CLI**).

---

## Funcionalidades

* **Cadastro no Banco de Dados:** Persistência de músicas, podcasts (com seus atributos específicos), usuários e playlists no MySQL.
* **Listagem Geral:** Consulta integrada trazendo os dados da superclasse e das subclasses (`Musica` e `Podcast`).
* **Busca por Nome:** Filtro dinâmico de músicas e podcasts cadastrados no banco.
* **Gerenciamento de Playlists:** Criação de playlists vinculadas a um usuário e associação polimórfica de conteúdos de áudio.

---

## Diagrama de Classes (UML)

A arquitetura do projeto utiliza a superclasse abstrata `ConteudoAudio` herdada pelas subclasses `Musica` e `Podcast`, além das relações de associação e agregação com `Usuario` e `Playlist`.

![Diagrama de Classes UML](diagrama.png)

---

## Tecnologias Utilizadas

* **Java** (JDK 17+)
* **MySQL** (Banco de Dados Relacional)
* **Spring JDBC (`JdbcTemplate`)** & **Apache Commons DBCP2**
* **MySQL Connector/J**
* **Git & GitHub**

---

## Configuração do Banco de Dados (MySQL)

1. Abra o **MySQL Workbench** (ou terminal MySQL) e execute o script de criação do banco (`schema.sql`):

```sql
CREATE DATABASE IF NOT EXISTS streaming_audio;
USE streaming_audio;

CREATE TABLE usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    data_login VARCHAR(50),
    genero_musical VARCHAR(80),
    biografia VARCHAR(255)
);

CREATE TABLE playlist (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    nome VARCHAR(150) NOT NULL,
    FOREIGN KEY (usuario_id) REFERENCES usuario(id)
);

CREATE TABLE conteudo_audio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(150) NOT NULL,
    artista VARCHAR(150) NOT NULL,
    tempo INT NOT NULL,
    tipo VARCHAR(20) NOT NULL
);

CREATE TABLE musica (
    conteudo_id INT PRIMARY KEY,
    genero_musical VARCHAR(80) NOT NULL,
    album VARCHAR(150) NOT NULL,
    FOREIGN KEY (conteudo_id) REFERENCES conteudo_audio(id)
);

CREATE TABLE podcast (
    conteudo_id INT PRIMARY KEY,
    numero_episodio INT NOT NULL,
    temporada INT NOT NULL,
    FOREIGN KEY (conteudo_id) REFERENCES conteudo_audio(id)
);

CREATE TABLE playlist_conteudo (
    playlist_id INT NOT NULL,
    conteudo_id INT NOT NULL,
    PRIMARY KEY (playlist_id, conteudo_id),
    FOREIGN KEY (playlist_id) REFERENCES playlist(id),
    FOREIGN KEY (conteudo_id) REFERENCES conteudo_audio(id)
);
```

2. Na classe `Conexao.java`, configure o usuário e a senha do seu ambiente MySQL local:

```java
dataSource.setUrl("jdbc:mysql://localhost:3306/streaming_audio");
dataSource.setUsername("root");
dataSource.setPassword("sua_senha");
```

---

## Como Executar a Aplicação

1. Clone este repositório:
   ```bash
   git clone [https://github.com.git](https://github.com/Raphael-O1/ProjetoIndividualJava.git)
   ```
2. Abra o projeto na sua IDE (**IntelliJ IDEA**).
3. Verifique se as bibliotecas (`mysql-connector-j`, `spring-jdbc` e `commons-dbcp2`) estão carregadas no projeto.
4. Execute a classe **`Main.java`** e utilize o menu no console:

```text
1 - Cadastrar Musica
2 - Cadastrar Podcast
3 - Listar Tudo
4 - Buscar por Nome
5 - Cadastrar Usuario
6 - Criar Playlist
7 - Adicionar Conteudo na Playlist
0 - Sair
```
