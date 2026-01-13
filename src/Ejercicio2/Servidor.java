package Ejercicio2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    private final static int PUERTO = 3000;

    public static void main(String[] args) {

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {
            while (true) {

                Socket cliente = servidor.accept();

                DataInputStream din = new DataInputStream(cliente.getInputStream());
                DataOutputStream dout = new DataOutputStream(cliente.getOutputStream());

                int num1 = din.readInt();
                int num2 = din.readInt();

                String tipoOperacion = din.readUTF();

                if (tipoOperacion.equals("+")) {

                    dout.writeUTF("El resultado de la suma es: " + (num1 + num2));

                } else if (tipoOperacion.equals("-")) {

                    dout.writeUTF("El resultado de la resta es: " + (num1 - num2));

                } else if (tipoOperacion.equals("*")) {

                    dout.writeUTF("El resultado de la multiplicacion es: " + (num1 * num2));

                } else  if (tipoOperacion.equals("/")) {

                    if (!(num2 == 0)) {
                        dout.writeUTF("El resultado de la division es: " + (num1 / num2));
                    } else {
                        dout.writeUTF("No se puede dividir entre 0");
                    }

                } else {

                    dout.writeUTF("\"" + tipoOperacion + "\"" + ": No es una operacion valida");

                }

                cliente.close();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

}
