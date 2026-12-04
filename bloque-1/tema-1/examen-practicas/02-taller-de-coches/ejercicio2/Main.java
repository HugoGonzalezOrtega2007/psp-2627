package ejercicio2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread chapa = new Chapa("Chapero");
        Thread mecanico = new Mecanico("Mecanico");
        Thread pintura = new Thread(new Pintura("Pinturesco"));

        mecanico.start();
        chapa.start();
        pintura.start();
        System.out.println("Hilos lanzados");
        mecanico.join();
        chapa.join();
        pintura.join();

        System.out.println("== Taller cerrado ==");
    }
}
