package main;

public class Principal {

    public static void main(String[] args) {
        System.out.println("Antes da janela: " + Thread.activeCount());
        MultiplaThread janela = new MultiplaThread();
        janela.setVisible(true);
        MultiplaThread janela2 = new MultiplaThread();
        janela2.setVisible(true);
        System.out.println("Depois da janela: " + Thread.activeCount());

    }
}
