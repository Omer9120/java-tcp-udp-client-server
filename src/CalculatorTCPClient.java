import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorTCPClient {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 9090;

        try (Socket socket = new Socket(host, 9090)) {
        	
        
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("Enter expression (num op num) or 'close' to exit: ");
                String userInput = scanner.nextLine();

                out.println(userInput); 

               if(userInput.equalsIgnoreCase("exit") || userInput.equalsIgnoreCase("close"))
               {
            	   System.out.println("Client closed.");
                   break;
               }

                String response = in.readLine();
                if (response != null) {
                	System.out.println(userInput + " = " + response);
                }
            }
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
        }
    }
}