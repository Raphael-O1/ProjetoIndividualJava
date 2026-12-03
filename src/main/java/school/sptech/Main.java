package school.sptech;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        ConteudoAudioDAO conteudoAudioDAO = new ConteudoAudioDAO();
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n1 - Cadastrar Musica");
            System.out.println("2 - Cadastrar Podcast");
            System.out.println("3 - Listar Tudo");
            System.out.println("4 - Buscar por Nome");
            System.out.println("5 - Cadastrar Usuario");
            System.out.println("6 - Criar Playlist");
            System.out.println("7 - Adicionar Conteudo na Playlist");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = Integer.parseInt(leitor.nextLine());

            if (opcao == 1) {
                System.out.print("Nome: ");
                String nome = leitor.nextLine();
                System.out.print("Artista: ");
                String artista = leitor.nextLine();
                System.out.print("Tempo (segundos): ");
                int tempo = Integer.parseInt(leitor.nextLine());
                System.out.print("Genero musical: ");
                String generoMusical = leitor.nextLine();
                System.out.print("Album: ");
                String album = leitor.nextLine();

                Musica musica = new Musica(null, nome, artista, tempo, generoMusical, album);
                conteudoAudioDAO.cadastrarMusica(musica);
                System.out.println("Musica cadastrada!");

            } else if (opcao == 2) {
                System.out.print("Nome: ");
                String nome = leitor.nextLine();
                System.out.print("Artista: ");
                String artista = leitor.nextLine();
                System.out.print("Tempo (segundos): ");
                int tempo = Integer.parseInt(leitor.nextLine());
                System.out.print("Numero do episodio: ");
                int numeroEpisodio = Integer.parseInt(leitor.nextLine());
                System.out.print("Temporada: ");
                int temporada = Integer.parseInt(leitor.nextLine());

                Podcast podcast = new Podcast(null, nome, artista, tempo, numeroEpisodio, temporada);
                conteudoAudioDAO.cadastrarPodcast(podcast);
                System.out.println("Podcast cadastrado!");

            } else if (opcao == 3) {
                List<Musica> musicas = conteudoAudioDAO.listarMusicas();
                for (Musica musica : musicas) {
                    System.out.println(musica.getId() + " - " + musica.getNome() + " (" + musica.getArtista() + ") | Album: " + musica.getAlbum() + " | Genero: " + musica.getGeneroMusical());
                }

                List<Podcast> podcasts = conteudoAudioDAO.listarPodcasts();
                for (Podcast podcast : podcasts) {
                    System.out.println(podcast.getId() + " - " + podcast.getNome() + " (" + podcast.getArtista() + ") | Temporada: " + podcast.getTemporada() + " | Episodio: " + podcast.getNumeroEpisodio());
                }

            } else if (opcao == 4) {
                System.out.print("Buscar nome: ");
                String nome = leitor.nextLine();

                List<Musica> musicas = conteudoAudioDAO.buscarMusicaPorNome(nome);
                for (Musica musica : musicas) {
                    System.out.println(musica.getId() + " - " + musica.getNome() + " | Album: " + musica.getAlbum());
                }

                List<Podcast> podcasts = conteudoAudioDAO.buscarPodcastPorNome(nome);
                for (Podcast podcast : podcasts) {
                    System.out.println(podcast.getId() + " - " + podcast.getNome() + " | Episodio: " + podcast.getNumeroEpisodio());
                }

            } else if (opcao == 5) {
                System.out.print("Nome do usuario: ");
                String nome = leitor.nextLine();
                System.out.print("Data de login: ");
                String dataLogin = leitor.nextLine();
                System.out.print("Genero musical favorito: ");
                String genero = leitor.nextLine();
                System.out.print("Biografia: ");
                String biografia = leitor.nextLine();

                Usuario usuario = new Usuario(nome, dataLogin, genero, biografia);
                conteudoAudioDAO.cadastrarUsuario(usuario);
                System.out.println("Usuario cadastrado!");

            } else if (opcao == 6) {
                System.out.println("Usuarios disponiveis:");
                for (String usuario : conteudoAudioDAO.listarUsuarios()) {
                    System.out.println(usuario);
                }

                System.out.print("ID do usuario criador: ");
                int usuarioId = Integer.parseInt(leitor.nextLine());
                System.out.print("Nome da playlist: ");
                String nomePlaylist = leitor.nextLine();

                conteudoAudioDAO.cadastrarPlaylist(usuarioId, nomePlaylist);
                System.out.println("Playlist criada!");

            } else if (opcao == 7) {
                System.out.println("Playlists disponiveis:");
                for (String playlist : conteudoAudioDAO.listarPlaylists()) {
                    System.out.println(playlist);
                }
                System.out.print("ID da playlist: ");
                int playlistId = Integer.parseInt(leitor.nextLine());

                System.out.println("Musicas e Podcasts disponiveis:");
                for (Musica musica : conteudoAudioDAO.listarMusicas()) {
                    System.out.println(musica.getId() + " - " + musica.getNome() + " (Musica)");
                }
                for (Podcast podcast : conteudoAudioDAO.listarPodcasts()) {
                    System.out.println(podcast.getId() + " - " + podcast.getNome() + " (Podcast)");
                }
                System.out.print("ID da musica ou podcast: ");
                int conteudoId = Integer.parseInt(leitor.nextLine());

                conteudoAudioDAO.adicionarConteudoNaPlaylist(playlistId, conteudoId);
                System.out.println("Conteudo adicionado na playlist!");
            }
        }
        leitor.close();
    }
}
