import java.io.IOException;
import java.net.ServerSocket;
import java.io.InputStream;
import java.net.Socket;

public class Main {

    public static void main(String[] args) {

        try {

            // Create server on port 6379
            ServerSocket server = new ServerSocket(6379);

            System.out.println("Redis Server Started!");
            System.out.println("Waiting for clients...");

            while (true) {

                Socket client = server.accept();
                System.out.println("Client Connected!");

                InputStream input = client.getInputStream();
                byte[] buffer = new byte[1024];
                int count = input.read(buffer);

                System.out.println("Bytes received : " + count);
                System.out.println(new String(buffer, 0, count));

            }

        } catch (IOException e) {

            System.out.println("Server Error: " + e.getMessage());

        }
    }
}
