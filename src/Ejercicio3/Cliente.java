package Ejercicio3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Cliente {

    private final static int PUERTO = 6000;

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        try (DatagramSocket socket = new DatagramSocket()) {

            byte[] buffer;

            System.out.println("Ingresa si quieres saber o no la hora (no pongas nada o pon \"HORA\")");
            String opcion = teclado.nextLine();

            buffer = opcion.getBytes();
            socket.send(new DatagramPacket(buffer, buffer.length, InetAddress.getLocalHost(), PUERTO));

            DatagramPacket packet = new DatagramPacket(new byte[1024], 1024);
            socket.receive(packet);

            String respuesta = new String(packet.getData(), 0, packet.getLength());
            System.out.println(respuesta);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
