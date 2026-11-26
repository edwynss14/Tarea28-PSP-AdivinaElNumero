import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Random;

public class ServidorHola {
    public static void main(String[] args){
        Random rd = new Random();
        try{
            ServerSocket servidor = new ServerSocket(6666);
            System.out.println("Esperando conexiones");

            Socket cliente = servidor.accept();
            System.out.println("Conectado desde " + cliente.getInetAddress());

            BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
            PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
            int secreto = rd.nextInt(1, 101);
            int intentos = 0;
            String linea;
            while((linea = entrada.readLine()) != null){
                if(linea.trim().equalsIgnoreCase("ADIOS")){
                    salida.println("Ok hasta luego");
                    break;
                } else if (!linea.trim().equalsIgnoreCase("ADIOS")) {
                    try{
                        int num = Integer.parseInt(linea.trim());
                        intentos += 1;
                        if (num < secreto){
                            salida.println("MAYOR");
                        } else if (num > secreto) {
                            salida.println("MENOR");
                        } else if (num == secreto) {
                            salida.println("Acierto en: " + intentos + " intentos");
                        }
                    }catch (NumberFormatException e){
                        salida.println("ERR Comando no válido");
                    }
                }
            }
            System.out.println("Cliente desconectado");

            entrada.close();
            salida.close();
            cliente.close();
            servidor.close();
        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
            System.out.println("Cliente desconectado");

        }
    }
}
