package Ejercicio2;

public class Productor implements Runnable {
    private final CintaTransportadora cinta;
    private final int cantidadPaquetes;
    private final int idProductor;

    public Productor(CintaTransportadora cinta, int idProductor, int cantidadPaquetes) {
        this.cinta = cinta;
        this.idProductor = idProductor;
        this.cantidadPaquetes = cantidadPaquetes;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= cantidadPaquetes; i++) {
                String paquete = "Paquete-P" + idProductor + "-" + i;
                cinta.colocarPaquete(paquete);
                Thread.sleep(200); // Pequeña pausa simulando fabricación
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}