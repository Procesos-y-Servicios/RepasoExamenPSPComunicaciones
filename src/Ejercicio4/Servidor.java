package Ejercicio4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class Servidor {

    private final static int PUERTO = 3000;

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {

            Socket socket = serverSocket.accept();

            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());
            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());

            Random random = new Random();
            int numeroAleatorio = random.nextInt(0, 100);

            while (true) {

                int numeroEnviado = dataInputStream.readInt();

                if (numeroEnviado == numeroAleatorio) {
                    dataOutputStream.writeUTF("Correcto");
                    break;
                } else if (numeroEnviado < numeroAleatorio) {
                    dataOutputStream.writeUTF("El numero es mayor");
                } else {
                    dataOutputStream.writeUTF("El numero es menor");
                }

            }

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
