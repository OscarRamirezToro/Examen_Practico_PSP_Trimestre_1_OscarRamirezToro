package Ejercicio2;

public class Consumidor implements Runnable {
    private final CintaTransportadora cinta;
    private final int cantidadPaquetes;

    public Consumidor(CintaTransportadora cinta, int cantidadPaquetes) {
        this.cinta = cinta;
        this.cantidadPaquetes = cantidadPaquetes;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= cantidadPaquetes; i++) {
                cinta.retirarPaquete();
                Thread.sleep(350); // Pequeña pausa simulando empaquetado/procesado
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}