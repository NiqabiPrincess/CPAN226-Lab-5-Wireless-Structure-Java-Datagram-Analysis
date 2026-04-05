import java.net.*;
import java.util.Scanner;
import java.io.*;

public class QuoteServer {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(5000);
        byte[] buffer = new byte[4096];

        System.out.println("Quote Server is listening on port 5000...");

        while (true) {
            // Step 1: Receive the incoming packet
            DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
            socket.receive(packet);

            System.out.println("Received request from: " + packet.getAddress());

            // Step 2: Fetch a random technology quote from the web API
            Scanner s = new Scanner(new URL("http://api.quotable.io/random?tags=technology").openStream());
            String webData = s.useDelimiter("\\A").next();
            s.close();

            System.out.println("Sending quote...");

            // Step 3: Send the quote back to the client
            byte[] quoteBytes = webData.getBytes();
            DatagramPacket responsePacket = new DatagramPacket(
                    quoteBytes,
                    quoteBytes.length,
                    packet.getAddress(),
                    packet.getPort());
            socket.send(responsePacket);
        }
    }
}