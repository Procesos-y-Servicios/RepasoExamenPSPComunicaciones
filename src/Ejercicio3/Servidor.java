package Ejercicio3;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Calendar;

public class Servidor {

    private final static int PUERTO = 6000;

    public static void main(String[] args) {

        try (DatagramSocket socket = new DatagramSocket(PUERTO)) {

            byte[] buffer;

            while (true) {

                DatagramPacket packet = new DatagramPacket(new byte[1024], 1024);
                socket.receive(packet);

                String contenido = new String(packet.getData(), 0, packet.getLength());
                System.out.println(contenido);

                if (contenido.trim().equals("HORA")) {

                    Calendar calendar = Calendar.getInstance();
                    String hora = "La hora es: " + calendar.get(Calendar.HOUR_OF_DAY);

                    buffer = hora.getBytes();

                    socket.send(new DatagramPacket(buffer, buffer.length, packet.getAddress(), packet.getPort()));

                } else {

                    String respuesta = "No has escogido hora";
                    buffer = respuesta.getBytes();

                    socket.send(new DatagramPacket(buffer, buffer.length, packet.getAddress(), packet.getPort()));

                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
