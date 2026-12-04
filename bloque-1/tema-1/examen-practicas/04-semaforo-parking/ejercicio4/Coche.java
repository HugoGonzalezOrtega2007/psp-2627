package ejercicio4;

public class Coche implements Runnable {
    private Semaforo semaforo;

    public Coche(Semaforo semaforo) {
        this.semaforo = semaforo;
    }

    @Override
    public void run() {
        try {
            semaforo.esperarVerde("coche-1");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
