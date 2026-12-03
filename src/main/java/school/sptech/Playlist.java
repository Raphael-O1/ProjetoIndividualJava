package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private Integer id;
    private Usuario criador;
    private String nome;
    private List<ConteudoAudio> conteudos;

    public Playlist(Integer id, Usuario criador, String nome) {
        this.id = id;
        this.criador = criador;
        this.nome = nome;
        this.conteudos = new ArrayList<>();
    }

    public void adicionarConteudo(ConteudoAudio conteudo) {
        if (conteudo != null) {
            this.conteudos.add(conteudo);
        }
    }

    public void removerConteudo(String nome) {
        this.conteudos.removeIf(c -> c.getNome().equalsIgnoreCase(nome));
    }

    public List<ConteudoAudio> buscarConteudoPorNome(String nome) {
        List<ConteudoAudio> resultados = new ArrayList<>();
        for (ConteudoAudio c : conteudos) {
            if (c.getNome().toLowerCase().contains(nome.toLowerCase())) {
                resultados.add(c);
            }
        }
        return resultados;
    }

    public Integer calcularTempoTotal() {
        int tempoTotal = 0;
        for (ConteudoAudio c : conteudos) {
            tempoTotal += c.getTempo();
        }
        return tempoTotal;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Usuario getCriador() {
        return criador;
    }

    public void setCriador(Usuario criador) {
        this.criador = criador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<ConteudoAudio> getConteudos() {
        return conteudos;
    }
}
