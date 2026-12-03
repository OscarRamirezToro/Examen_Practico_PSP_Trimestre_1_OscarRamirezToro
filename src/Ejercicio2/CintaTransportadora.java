package Ejercicio2;

import java.util.LinkedList;

public class CintaTransportadora {
    private final LinkedList<String> cinta = new LinkedList<>();
    private final int capacidadMaxima = 3;

    public synchronized void colocarPaquete(String paquete) throws InterruptedException {
        while (cinta.size() == capacidadMaxima) {
            wait();
        }

        cinta.addLast(paquete);
        System.out.println("[+] " + Thread.currentThread().getName() + " colocó: " + paquete
                + " | Cinta actual: " + cinta);
        notifyAll();
    }

    public synchronized String retirarPaquete() throws InterruptedException {
        while (cinta.isEmpty()) {
            wait();
        }

        String paquete = cinta.removeFirst();
        System.out.println("[-] " + Thread.currentThread().getName() + " retiró: " + paquete
                + " | Cinta actual: " + cinta);
        notifyAll();
        return paquete;
    }
}