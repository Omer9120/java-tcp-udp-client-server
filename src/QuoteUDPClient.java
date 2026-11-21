import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class QuoteUDPClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 8080;

        try (DatagramSocket socket = new DatagramSocket();
        	     Scanner scanner = new Scanner(System.in))
            {

            InetAddress serverAddress = InetAddress.getByName("localhost");
            byte[] receiveBuffer = new byte[1024];

            while (true) {
                System.out.print("Enter GET for a quote or exit to quit: ");
                String userInput = scanner.nextLine();

                byte[] sendData = userInput.getBytes();
                DatagramPacket sPacket = new DatagramPacket(sendData, sendData.length, serverAddress, 8080);
                socket.send(sPacket);
                		
                if(userInput.equalsIgnoreCase("exit") || userInput.equalsIgnoreCase("close"))
                {
             	   System.out.println("Client closed.");
                    break;
                }

                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                socket.receive(receivePacket);

                String quote = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Quote received: " + quote);
            }
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}