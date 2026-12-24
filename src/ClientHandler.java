import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class ClientHandler {

    private final Socket client;

    public ClientHandler(Socket client) {
        this.client = client;
    }

    public void handle() throws IOException {
        System.out.println("Client Connected!");

        InputStream input = client.getInputStream();
        byte[] buffer = new byte[1024];
        OutputStream output = client.getOutputStream();

        while (true) {
            int count = input.read(buffer);
            if (count == -1) {
                System.out.println("Client disconnected");
                break;
            }

            String message = new String(buffer, 0, count);
            System.out.println("Bytes received : " + count);
            System.out.println(message);

            if (message.contains("PING")) {
                output.write("+PONG\r\n".getBytes());
                output.flush();
                System.out.println("Replied : PONG");
            }
        }
    }
}