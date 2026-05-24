import models.Guerreiro;

public class Main {

    public static void main(String[] args) {

        Guerreiro guerreiro1 = new Guerreiro("Arthur", 10, 100, "Espada");
        Guerreiro guerreiro2 = new Guerreiro("Ragnar", 8, 80, "Machado");

        System.out.println("=== Informacoes do Guerreiro 1 ===");
        guerreiro1.exibirInfo();

        System.out.println();

        System.out.println("=== Informacoes do Guerreiro 2 ===");
        guerreiro2.exibirInfo();

        System.out.println();

        System.out.println("=== Ataques do Guerreiro 1 ===");
        guerreiro1.atacar();
        guerreiro1.atacar(25);
        guerreiro1.atacar(40, "Dragao");

        System.out.println();

        System.out.println("=== Comparacao de Vida ===");

        if (guerreiro1.getPontosDeVida() > guerreiro2.getPontosDeVida()) {
            System.out.println(guerreiro1.getNome() + " esta em melhor estado.");
        } else if (guerreiro2.getPontosDeVida() > guerreiro1.getPontosDeVida()) {
            System.out.println(guerreiro2.getNome() + " esta em melhor estado.");
        } else {
            System.out.println("Os dois guerreiros estao com a mesma quantidade de vida.");
        }
    }
}