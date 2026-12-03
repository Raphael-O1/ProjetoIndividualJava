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
