package com.mycompany.servidortcp;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class ServidorTCP {
    public static void main(String[] args) {
        final int PUERTO = 6000;

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            System.out.println("Servidor TCP escuchando en el puerto " + PUERTO + "...");

            // Aceptar conexión del cliente
            Socket socket = servidor.accept();
            System.out.println("Cliente conectado.");

            // Canales de entrada y salida
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);

            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("Cliente dice: " + mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    salida.println("Conexión cerrada por el cliente.");
                    break;
                }

                // Responder al cliente
                salida.println("Servidor recibió: " + mensaje);
            }

            socket.close();
            System.out.println("Servidor cerrado.");
        } catch (Exception e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}