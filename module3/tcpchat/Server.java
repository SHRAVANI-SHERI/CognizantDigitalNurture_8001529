import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {

        try {
            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server started... waiting for client");

            Socket socket = server.accept();
            System.out.println("Client connected");

            BufferedReader br = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            String msg = br.readLine();
            System.out.println("Client: " + msg);

            socket.close();
            server.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
