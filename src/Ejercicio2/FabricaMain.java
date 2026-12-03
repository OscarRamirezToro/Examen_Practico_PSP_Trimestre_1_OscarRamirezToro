package Ejercicio2;

public class FabricaMain {
    public static void main(String[] args) {
        CintaTransportadora cinta = new CintaTransportadora();

        Thread p1 = new Thread(new Productor(cinta, 1, 6), "Productor-1");
        Thread p2 = new Thread(new Productor(cinta, 2, 6), "Productor-2");

        Thread c1 = new Thread(new Consumidor(cinta, 4), "Consumidor-1");
        Thread c2 = new Thread(new Consumidor(cinta, 4), "Consumidor-2");
        Thread c3 = new Thread(new Consumidor(cinta, 4), "Consumidor-3");

        p1.start();
        p2.start();
        c1.start();
        c2.start();
        c3.start();

        try {
            p1.join();
            p2.join();
            c1.join();
            c2.join();
            c3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("\nProducción y consumo finalizados sin bloqueos.");
    }
}