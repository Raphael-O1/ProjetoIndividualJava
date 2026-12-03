package school.sptech;

public class Podcast extends ConteudoAudio {
    private Integer numeroEpisodio;
    private Integer temporada;

    public Podcast(Integer id, String nome, String artista, Integer tempo, Integer numeroEpisodio, Integer temporada) {
        super(id, nome, artista, tempo);
        this.numeroEpisodio = numeroEpisodio;
        this.temporada = temporada;
    }
    public Podcast() {}


    public void baixarEpisodio() {
        System.out.println("Baixando episódio " + numeroEpisodio + " (" + nome + ")...");
    }

    public void retomarDeOndeParou(Integer segundos) {
        System.out.println("Retomando '" + nome + "' a partir de " + segundos + " segundos.");
    }

    public void alterarVelocidade(Double velocidade) {
        System.out.println("Velocidade de reprodução alterada para " + velocidade + "x.");
    }

    public Integer getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(Integer numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    public Integer getTemporada() {
        return temporada;
    }

    public void setTemporada(Integer temporada) {
        this.temporada = temporada;
    }
}

