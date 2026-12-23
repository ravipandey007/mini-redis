import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {

    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(6379);

            System.out.println("Redis Server Started!");
            System.out.println("Waiting for clients...");

            while (true) {
                Socket client = server.accept();
                new ClientHandler(client).handle();
            }

        } catch (IOException e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}