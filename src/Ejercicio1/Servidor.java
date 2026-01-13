package Ejercicio1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static void main(String[] args) {
       try (ServerSocket ss = new ServerSocket(6000)) {
           while (true) {

               Socket cliente = ss.accept();
               DataInputStream din = new DataInputStream(cliente.getInputStream());

               String respuesta = din.readUTF();

               System.out.println(respuesta);

               DataOutputStream dout = new DataOutputStream(cliente.getOutputStream());
               dout.writeUTF(respuesta.toUpperCase());

               cliente.close();
           }
       } catch (IOException e) {
           System.out.println("Error al iniciar el servidor");
       }

    }

}
