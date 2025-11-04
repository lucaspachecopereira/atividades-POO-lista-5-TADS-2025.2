import java.util.ArrayList;
public class videoGame {
    public String nome;
   public String modelo;
    ArrayList<String> JogosDIsponiveis = new ArrayList<>();

    public void listarjogos() {
        System.out.println("Jogos disponiveis: ");
        for (String jogo : JogosDIsponiveis) {
            System.out.println("\t" + jogo);
        }
    }

    public void adicionarJogo(String novojogo) {
        JogosDIsponiveis.add(novojogo);
    }
}