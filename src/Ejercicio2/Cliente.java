package Ejercicio2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {

    private final static int PUERTO = 3000;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Hacemos las peticiones
        System.out.print("Introduce un numero: ");
        int num1 = Integer.parseInt(sc.next());
        System.out.print("Introduce otro numero: ");
        int num2 = Integer.parseInt(sc.next());
        System.out.print("Introduce un tipo de operacion (+,-,*,/): ");
        String tipoOperacion = sc.next();

        try (Socket socket = new Socket("localhost", PUERTO)) { // Nos conectamos al server

            // Datas para recibir y mandar respectivamente
            DataInputStream din = new DataInputStream(socket.getInputStream());
            DataOutputStream dout = new DataOutputStream(socket.getOutputStream());

            // Bloque de numeros y operacion
            dout.writeInt(num1);
            dout.writeInt(num2);
            dout.writeUTF(tipoOperacion);

            // Recibimos respuesta
            String respuesta = din.readUTF();

            System.out.println(respuesta);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
