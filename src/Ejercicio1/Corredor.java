package Ejercicio1;

import java.util.concurrent.atomic.AtomicBoolean;

public class Corredor implements Runnable {
    private final String nombre;
    private final int tiempoPorMetroMs;
    private final int distanciaMeta;
    private final AtomicBoolean hayGanador;

    public Corredor(String nombre, int segundosPorMetro, int distanciaMeta, AtomicBoolean hayGanador) {
        this.nombre = nombre;
        this.tiempoPorMetroMs = segundosPorMetro * 1000;
        this.distanciaMeta = distanciaMeta;
        this.hayGanador = hayGanador;
    }

    @Override
    public void run() {
        for (int metro = 1; metro <= distanciaMeta; metro++) {
            // Si el otro participante ya ganó, detenemos el avance
            if (hayGanador.get()) {
                break;
            }

            try {
                Thread.sleep(tiempoPorMetroMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            // Volvemos a comprobar tras despertar por si el otro ganó mientras dormía
            if (hayGanador.get()) {
                break;
            }

            System.out.println(nombre + ": Metro " + metro + " / " + distanciaMeta);

            if (metro == distanciaMeta) {
                // compareAndSet garantiza que solo el primer hilo que llegue entre aquí
                if (hayGanador.compareAndSet(false, true)) {
                    System.out.println("\n¡FIN DE LA CARRERA! El ganador es: " + nombre.toUpperCase() + "!");
                }
            }
        }
    }
}