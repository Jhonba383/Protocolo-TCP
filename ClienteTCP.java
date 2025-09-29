import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClienteTCP {
    public static void main(String[] args) {
        final String SERVIDOR = "localhost"; // Dirección del servidor
        final int PUERTO = 6000;

        try (Socket socket = new Socket(SERVIDOR, PUERTO)) {
            System.out.println("Conectado al servidor TCP en " + SERVIDOR + ":" + PUERTO);

            // Canales de entrada y salida
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);
            String mensaje;

            do {
                System.out.print("Escribe un mensaje (o 'salir' para terminar): ");
                mensaje = sc.nextLine();

                // Enviar al servidor
                salida.println(mensaje);

                // Leer respuesta
                String respuesta = entrada.readLine();
                System.out.println("Servidor responde: " + respuesta);

            } while (!mensaje.equalsIgnoreCase("salir"));

            System.out.println("Cliente cerrado.");
        } catch (Exception e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}