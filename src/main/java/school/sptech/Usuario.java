package school.sptech;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nome;
    private String dataLogin;
    private String generoMusical;
    private String biografia;
    private List<Playlist> playlists;
    private List<Usuario> seguindo;

    public Usuario(String nome, String dataLogin, String generoMusical, String biografia) {
        this.nome = nome;
        this.dataLogin = dataLogin;
        this.generoMusical = generoMusical;
        this.biografia = biografia;
        this.playlists = new ArrayList<>();
        this.seguindo = new ArrayList<>();
    }

    public void seguirUsuario(Usuario usuario) {
        if (usuario != null && !usuario.equals(this) && !seguindo.contains(usuario)) {
            this.seguindo.add(usuario);
            System.out.println(this.nome + " agora está seguindo " + usuario.getNome());
        }
    }

    public void criarPlaylist(String nome) {
        int novoId = this.playlists.size() + 1;
        Playlist novaPlaylist = new Playlist(novoId, this, nome);
        this.playlists.add(novaPlaylist);
        System.out.println("Playlist '" + nome + "' criada por " + this.nome);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDataLogin() {
        return dataLogin;
    }

    public void setDataLogin(String dataLogin) {
        this.dataLogin = dataLogin;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public List<Usuario> getSeguindo() {
        return seguindo;
    }
}

