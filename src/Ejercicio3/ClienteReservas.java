package Ejercicio3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteReservas {
    private static final String HOST = "localhost";
    private static final int PUERTO = 6700;

    public static void main(String[] args) {
        try (Socket socket = new Socket(HOST, PUERTO);
             BufferedReader entradaServidor = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter salidaServidor = new PrintWriter(socket.getOutputStream(), true);
             Scanner teclado = new Scanner(System.in)) {

            // Leer mensaje de bienvenida del servidor
            System.out.println("Servidor: " + entradaServidor.readLine());

            String comandoUsuario;
            while (true) {
                System.out.print("\nIntroduce comando: ");
                comandoUsuario = teclado.nextLine().trim();

                if (comandoUsuario.isEmpty()) {
                    continue;
                }

                salidaServidor.println(comandoUsuario);

                String respuesta = entradaServidor.readLine();
                if (respuesta != null) {
                    System.out.println("Servidor: " + respuesta);
                }

                if (comandoUsuario.equalsIgnoreCase("SALIR")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.err.println("Error al conectar con el servidor: " + e.getMessage());
        }
    }
}