package ejercicio2;

public class Mecanico extends Thread {
    public Mecanico(String nombre) {
    }

    public void run () {
        for (int i = 1; i<=5; i++) {
            System.out.println("[" + Thread.currentThread().getName() + "] Intervención número " + i);
            dormir(50);
        }
    }

    private static void dormir (long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
