import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try{
            Socket socket = new Socket("localhost", 6666);
            BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            while(true){
                System.out.println("Introduce un número o ADIOS");
                String teclado = scanner.nextLine();
                salida.println(teclado);

                String respuesta = entrada.readLine();
                if(respuesta == null){
                    System.out.println("Servidor desconectado");
                    break;
                }
                System.out.println(respuesta);

                if(teclado.trim().equalsIgnoreCase("ADIOS")){
                    break;
                }
            }

            entrada.close();
            salida.close();
            socket.close();

        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
        }
    }
}
