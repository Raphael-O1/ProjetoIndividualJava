package school.sptech;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.ArrayList;
import java.util.List;

public class ConteudoAudioDAO {
    private JdbcTemplate con;

    public ConteudoAudioDAO() {
        Conexao conexao = new Conexao();
        this.con = conexao.getConexaoDoBanco();
    }

    public void cadastrarMusica(Musica m) {
        con.update("INSERT INTO conteudo_audio (nome, artista, tempo, tipo) VALUES (?, ?, ?, ?)",
                m.getNome(), m.getArtista(), m.getTempo(), "MUSICA");

        Integer id = con.queryForObject("SELECT MAX(id) FROM conteudo_audio", Integer.class);
        m.setId(id);

        con.update("INSERT INTO musica (conteudo_id, genero_musical, album) VALUES (?, ?, ?)",
                id, m.getGeneroMusical(), m.getAlbum());
    }

    public void cadastrarPodcast(Podcast p) {
        con.update("INSERT INTO conteudo_audio (nome, artista, tempo, tipo) VALUES (?, ?, ?, ?)",
                p.getNome(), p.getArtista(), p.getTempo(), "PODCAST");

        Integer id = con.queryForObject("SELECT MAX(id) FROM conteudo_audio", Integer.class);
        p.setId(id);

        con.update("INSERT INTO podcast (conteudo_id, numero_episodio, temporada) VALUES (?, ?, ?)",
                id, p.getNumeroEpisodio(), p.getTemporada());
    }

    public List<Musica> listarMusicas() {
        String sql = "SELECT c.id, c.nome, c.artista, c.tempo, m.genero_musical, m.album " +
                "FROM conteudo_audio c JOIN musica m ON c.id = m.conteudo_id";

        return con.query(sql, new BeanPropertyRowMapper<>(Musica.class));
    }

    public List<Podcast> listarPodcasts() {
        String sql = "SELECT c.id, c.nome, c.artista, c.tempo, p.numero_episodio, p.temporada " +
                "FROM conteudo_audio c JOIN podcast p ON c.id = p.conteudo_id";

        return con.query(sql, new BeanPropertyRowMapper<>(Podcast.class));
    }

    public List<Musica> buscarMusicaPorNome(String nome) {
        String sql = "SELECT c.id, c.nome, c.artista, c.tempo, m.genero_musical, m.album " +
                "FROM conteudo_audio c JOIN musica m ON c.id = m.conteudo_id " +
                "WHERE c.nome LIKE ?";

        return con.query(sql, new BeanPropertyRowMapper<>(Musica.class), "%" + nome + "%");
    }

    public List<Podcast> buscarPodcastPorNome(String nome) {
        String sql = "SELECT c.id, c.nome, c.artista, c.tempo, p.numero_episodio, p.temporada " +
                "FROM conteudo_audio c JOIN podcast p ON c.id = p.conteudo_id " +
                "WHERE c.nome LIKE ?";

        return con.query(sql, new BeanPropertyRowMapper<>(Podcast.class), "%" + nome + "%");
    }
}

