package org.example.lutacursopoo;

public class UltraCombatGegeka {
    public static void main(String[] args) {

        // CLASSE de criação do Objeto Lutador
        Lutador l[] = new Lutador[6];

        l[0] = new Lutador("PrettyBoy", "França", 31, 1.75f,68.9f,11,2,1);
        l[1] = new Lutador("Putscript", "Branzil", 29, 1.68f,57.8f,14,2,3);
        l[2] = new Lutador("Snapshadow", "EUA", 35, 1.65f,80.9f,12,2,1);
        l[3] = new Lutador("DeadCode", "Austrália", 28, 1.93f,81.6f,13,0,2);
        l[4] = new Lutador("UFOCobol", "Brasil", 37, 1.70f,119.3f,5,4,3);
        l[5] = new Lutador("Nerdaart", "EUA", 30, 1.81f,105.7f,12,2,4);


        // l[4].ganharLuta();
        // l[3].apresentar();
        //l[4].perderLuta();
        //l[4].status();

        Luta UCG01 = new Luta();
        UCG01.marcaLuta(l[2], l[3]);
        UCG01.lutar();
        l[2].status();
        l[3].status();
    }
}
