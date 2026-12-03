package school.sptech;

public class Musica extends ConteudoAudio {
    private String generoMusical;
    private String album;

    public Musica(Integer id, String nome, String artista, Integer tempo, String generoMusical, String album) {
        super(id, nome, artista, tempo);
        this.generoMusical = generoMusical;
        this.album = album;
    }
    public Musica() {}


    public void favoritar() {
        System.out.println("Música '" + nome + "' adicionada aos favoritos!");
    }

    public String exibirLetra() {
        return "Letra da música: " + nome + " (" + artista + ")...";
    }

    public String obterInformacoes() {
        return "Música: " + nome + " | Artista: " + artista + " | Álbum: " + album + " | Gênero: " + generoMusical;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }
}
