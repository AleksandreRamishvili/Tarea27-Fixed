import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) {

        try{
            InetSocketAddress addr = new InetSocketAddress("localhost", 6666);
            ServerSocket server = new ServerSocket();
            server.bind(addr);

            System.out.println("Waiting for connections");

            Socket socket = server.accept();
            System.out.println("Client connected");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);

            String message;
            while (true){
                message = reader.readLine();
                if (message.equals("goodbye") || message == null){
                    break;
                }
                writer.println("ECHO: " + message);
                System.out.println("Client said: " + message);
            }


            socket.close();
            server.close();

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}