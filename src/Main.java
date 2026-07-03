import Model.Personagem;
import Model.Mago;
import Model.Arqueiro;
import Model.Guerreiro;

public class Main {
    public static void main(String[] args) {

        System.out.println(" ");

        System.out.println("Aloy");
        Arqueiro aloy = new Arqueiro ();
        aloy.hp();
        aloy.mp();
        aloy.level();
        aloy.exp();
        aloy.atq();
        aloy.def();
        aloy.atacar();
        aloy.descansar();
        aloy.sk1();
        aloy.sk2();
        aloy.ult();

        System.out.println(" ");

        System.out.println("Merlin");
        Mago merlin = new Mago();
        merlin.hp();
        merlin.mp();
        merlin.level();
        merlin.exp();
        merlin.atq();
        merlin.def();
        merlin.atacar();
        merlin.descansar();
        merlin.sk1();
        merlin.sk2();
        merlin.ult();

        System.out.println(" ");

        System.out.println("Vikin");
        Guerreiro vikin = new Guerreiro();
        vikin.hp();
        vikin.mp();
        vikin.level();
        vikin.exp();
        vikin.atq();
        vikin.def();
        vikin.atacar();
        vikin.descansar();
        vikin.sk1();
        vikin.sk2();
        vikin.ult();
    }
}