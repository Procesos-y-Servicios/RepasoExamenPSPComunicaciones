package Ejercicio1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

public class Cliente {

    private final static int PUERTO = 6000;

    public static void main(String[] args) {

        try (Socket socket = new Socket("localhost", PUERTO)){

            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            dos.writeUTF("Hola");
            dos.flush();

            DataInputStream din = new DataInputStream(socket.getInputStream());
            String respuesta = din.readUTF();
            System.out.println(respuesta);

        } catch (IOException e) {
            System.out.println("Error al conectarse al servidor");
        }

    }

}
