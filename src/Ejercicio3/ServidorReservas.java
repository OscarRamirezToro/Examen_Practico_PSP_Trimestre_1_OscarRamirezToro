package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ServidorReservas {
    private static final int PUERTO = 6700;
    // false = libre, true = reservado (índices 0 a 9 corresponden a asientos 1 a 10)
    private static final boolean[] asientos = new boolean[10];

    public static void main(String[] args) {
        System.out.println("Servidor de reservas iniciado en el puerto " + PUERTO + "...");

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            while (true) {
                System.out.println("\nEsperando conexión de un cliente...");
                try (Socket clienteSocket = serverSocket.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(clienteSocket.getInputStream()));
                     PrintWriter salida = new PrintWriter(clienteSocket.getOutputStream(), true)) {

                    System.out.println("Cliente conectado desde: " + clienteSocket.getInetAddress());
                    salida.println("Conectado al sistema de reservas. Comandos: LIBRES | RESERVAR <1-10> | SALIR");

                    String linea;
                    while ((linea = entrada.readLine()) != null) {
                        String comando = linea.trim();

                        if (comando.equalsIgnoreCase("SALIR")) {
                            salida.println("Desconectando... ¡Hasta pronto!");
                            break;
                        } else if (comando.equalsIgnoreCase("LIBRES")) {
                            salida.println(obtenerAsientosLibres());
                        } else if (comando.toUpperCase().startsWith("RESERVAR ")) {
                            salida.println(procesarReserva(comando));
                        } else {
                            salida.println("ERROR: Comando no reconocido. Usa LIBRES, RESERVAR <num> o SALIR.");
                        }
                    }
                    System.out.println("Cliente desconectado. Listo para el siguiente.");
                } catch (IOException e) {
                    System.err.println("Error en la comunicación con el cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("No se pudo iniciar el servidor: " + e.getMessage());
        }
    }

    private static String obtenerAsientosLibres() {
        List<Integer> libres = new ArrayList<>();
        for (int i = 0; i < asientos.length; i++) {
            if (!asientos[i]) {
                libres.add(i + 1);
            }
        }
        if (libres.isEmpty()) {
            return "No quedan asientos libres.";
        }
        return "Asientos disponibles: " + libres;
    }

    private static String procesarReserva(String comando) {
        String[] partes = comando.split("\\s+");
        if (partes.length != 2) {
            return "ERROR: Formato incorrecto. Uso: RESERVAR <num>";
        }

        try {
            int numAsiento = Integer.parseInt(partes[1]);
            if (numAsiento < 1 || numAsiento > 10) {
                return "ERROR: El número de asiento debe estar entre 1 y 10.";
            }

            int indice = numAsiento - 1;
            if (asientos[indice]) {
                return "RECHAZADA: El asiento " + numAsiento + " ya está ocupado.";
            } else {
                asientos[indice] = true;
                return "CONFIRMADA: Asiento " + numAsiento + " reservado con éxito.";
            }
        } catch (NumberFormatException e) {
            return "ERROR: '" + partes[1] + "' no es un número válido.";
        }
    }
}