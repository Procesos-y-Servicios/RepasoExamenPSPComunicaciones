package Ejercicio4;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    private final static int PUERTO = 3000;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String respuesta = "";

        try (Socket socket = new Socket("localhost", PUERTO)) {

            DataOutputStream dataOutputStream = new DataOutputStream(socket.getOutputStream());
            DataInputStream dataInputStream = new DataInputStream(socket.getInputStream());

            do {

                System.out.print("Ingrese un numero: ");
                int numero = sc.nextInt();

                dataOutputStream.writeInt(numero);
                dataOutputStream.flush();

                respuesta = dataInputStream.readUTF();

                System.out.println(respuesta);

            } while (!respuesta.equals("Correcto"));

        } catch (IOException e) {
            e.printStackTrace();
        }

    }

}
