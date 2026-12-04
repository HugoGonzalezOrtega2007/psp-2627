package ejercicio2;

public class Chapa extends Thread {
    public Chapa(String nombre) {
    }

    public void run () {
        for (int i = 1; i<=5; i++) {
            System.out.println("[" + Thread.currentThread().getName() + "] Reparación número " + i);
            dormir(20);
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
