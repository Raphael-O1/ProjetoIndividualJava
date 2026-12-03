package school.sptech;

public abstract class ConteudoAudio {
    protected Integer id;
    protected String nome;
    protected String artista;
    protected Integer tempo; // em segundos

    public ConteudoAudio(Integer id, String nome, String artista, Integer tempo) {
        this.id = id;
        this.nome = nome;
        this.artista = artista;
        this.tempo = tempo;
    }
    public ConteudoAudio() {}


    public void reproduzir() {
        System.out.println("Reproduzindo: " + nome + " - " + artista);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public Integer getTempo() {
        return tempo;
    }

    public void setTempo(Integer tempo) {
        this.tempo = tempo;
    }
}
