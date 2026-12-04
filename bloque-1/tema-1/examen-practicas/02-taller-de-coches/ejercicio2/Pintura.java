package ejercicio2;

public class Pintura implements Runnable {
    public Pintura(String nombre) {
    }

    public void run () {
        for (int i = 1; i<=5; i++) {
            System.out.println("[" + Thread.currentThread().getName() + "] Capa número " + i + " completada");
            dormir(20);
        }
    }

    private static void dormir (long ms) {
            try {
                Thread.sleep(ms);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
