package Ejercicio1;

import java.util.concurrent.atomic.AtomicBoolean;

public class CarreraMain {
    public static void main(String[] args) {
        final int META = 10;
        AtomicBoolean hayGanador = new AtomicBoolean(false);

        Thread conejo = new Thread(new Corredor("Conejo", 1, META, hayGanador));
        Thread tortuga = new Thread(new Corredor("Tortuga", 5, META, hayGanador));

        System.out.println("¡Comienza la carrera de " + META + " metros!\n");
        conejo.start();
        tortuga.start();
    }
}