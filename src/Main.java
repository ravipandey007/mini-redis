
import java.io.IOException;
import java.net.ServerSocket;

public class Main {

    public static void main(String[] args) {

        try {

            // Create server on port 6379
            ServerSocket server = new ServerSocket(6379);

            System.out.println("Redis Server Started!");
            System.out.println("Waiting for clients...");

            while (true) {

                // Wait for client connection
                server.accept();

                System.out.println("Client Connected!");

            }

        } catch (IOException e) {

            System.out.println("Server Error: " + e.getMessage());

        }
    }
}
