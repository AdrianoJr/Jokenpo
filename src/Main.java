import java.util.ArrayList;
import java.util.List;

public class Main {

    public enum Resultado{
        GANHOU,
        PERDEU,
        EMPATOU;
    }

    public static class Gesto{
        private String acao;
        private List<Gesto> ganha;
        private List<Gesto> perde;

        public Gesto(String acao, List<Gesto> ganha, List<Gesto> perde) {
            this.acao = acao;
            this.ganha = ganha;
            this.perde = perde;
        }

        public String getAcao() {
            return acao;
        }

        public List<Gesto> getGanha() {
            return ganha;
        }

        public List<Gesto> getPerde() {
            return perde;
        }
    }

    public static class Mao{
        private Gesto gesto;

        public Mao(Gesto gesto) {
            this.gesto = gesto;
        }

        public Gesto getGesto() {
            return gesto;
        }

        public void setGesto(Gesto gesto) {
            this.gesto = gesto;
        }
    }

    public static class Jogar{

        private final Mao jogador1;
        private final Mao jogador2;

        public Jogar(Mao jogador1, Mao jogador2) {
            this.jogador1 = jogador1;
            this.jogador2 = jogador2;
        }

        public static Resultado calcularResultado(Mao jogador1, Mao jogador2){
            if(jogador1.getGesto().equals(jogador2.getGesto())){
                return Resultado.EMPATOU;
            }
            if(jogador1.getGesto().getGanha().contains(jogador2.getGesto())){
                return Resultado.GANHOU;
            }
            else return Resultado.PERDEU;
        }
    }

    public static void main(String[] args) {

        // Instancia os objetos
        Gesto pedra = new Gesto("Pedra", new ArrayList<>(), new ArrayList<>());
        Gesto papel = new Gesto("Papel", new ArrayList<>(), new ArrayList<>());
        Gesto tesoura = new Gesto("Tesoura", new ArrayList<>(), new ArrayList<>());


        // Configura pedra
        pedra.getGanha().add(tesoura);
        pedra.getPerde().add(papel);

        // Configura tesoura
        tesoura.getGanha().add(papel);
        tesoura.getPerde().add(pedra);

        // Configura papel
        papel.getGanha().add(pedra);
        papel.getPerde().add(tesoura);

        // O jogo em si
        Mao jogador1 = new Mao(pedra);
        Mao jogador2 = new Mao(papel);

        Resultado resultado = Jogar.calcularResultado(jogador1, jogador2);

        System.out.println(resultado);
    }
}