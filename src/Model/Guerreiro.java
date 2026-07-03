package Model;

import Interface.Ataque;

public class Guerreiro extends Personagem implements Ataque{

    @Override
    public void sk1() {
        System.out.println("ataque baixo = -20");
    }

    @Override
    public void sk2() {
        System.out.println("ataque medio = -50");
    }

    @Override
    public void ult() {
        System.out.println("ataque ultra = -80");
    }
}
