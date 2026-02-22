package org.example.banco;

public class UsuarioBanco {
    static void main() {
        ContaBanco p1 = new ContaBanco();
        p1.setNumConta(8888);
        p1.setDonoConta("Geovane");
        p1.abrirConta("CC");

        ContaBanco p2 = new ContaBanco();
        p2.setNumConta(6325);
        p2.setDonoConta("Jamille");
        p2.abrirConta("CP");


        p1.depositar(100);
        p2.depositar(500);;
        
        p1.sacar(150);
        p2.sacar(100);

        p1.fecharConta();

        p1.estadoAtual();;
        p2.estadoAtual();
    }
}
