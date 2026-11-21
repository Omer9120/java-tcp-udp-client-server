import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Random;

public class QuoteUDPServer {
    public static void main(String[] args) {
        int port = 8080;

        
        String[] quotes = {
        		
        		"I am profoundly grateful for this opportunity to carry Apple's mission forward.",
        		"Our momentum is real.",
        		"a copilot, not as an autopilot",
        		"more profound than fire or electricity.",
        		"AI is a once-in-a-lifetime opportunity."
        		
        };

        Random random = new Random();

        try (DatagramSocket socket = new DatagramSocket(8080)) {
        	System.out.println("UDP Quote server listening on port 8080 ");
        	
        	byte[] receiveBuffer = new byte[1024];

            while (true) {
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                
                socket.receive(receivePacket);
                String request = new String(receivePacket.getData(), 0, receivePacket.getLength()).trim();
                System.out.println("Request received: " + request);

                
                if(request.equalsIgnoreCase("exit") || request.equalsIgnoreCase("close"))
                {
             	   System.out.println("Client closed.");
                    break;
                }

                String response;
                if (request.equalsIgnoreCase("GET")) {
                	response = quotes[random.nextInt(quotes.length)];
                } else {
                    response = "Error: Invalid request. Use GET or exit.";
                }

                byte[] sendData = response.getBytes();
               DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, receivePacket.getAddress(), receivePacket.getPort());
               socket.send(sendPacket);
            }
        	
        	
    

        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
    
    
    
    
    
    
    
}