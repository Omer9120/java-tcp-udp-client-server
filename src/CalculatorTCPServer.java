import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class CalculatorTCPServer {
    public static void main(String[] args) {
        int port = 9090;

        try (ServerSocket serverSocket = new ServerSocket(9090)) {
            
            System.out.println("Server is listening on port 9090");

            try (Socket clientSocket = serverSocket.accept()) {
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            	  PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            	 System.out.println("Client is Connected to the server");
            	 
            	 
            	
            	 
            	 String expression;
            	 while((expression = in.readLine()) != null)
            	 {
            		 if (expression.equalsIgnoreCase("exit") || expression.equalsIgnoreCase("close")) {
                         System.out.println("Client requested to close connection.");
                         break;
                     }

                     System.out.println("Received expression: " + expression);
                     String response = evaluateExpression(expression);
                     out.println(response);
            	 }
            	 System.out.println("Client disconnected.");

            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
    private static String evaluateExpression(String expression) {
  
        String[] parts = expression.split(" ", -1);
        if (parts.length != 3) {
            return "Error: Invalid expression";
        }

        double num1, num2;
        try {
            num1 = Double.parseDouble(parts[0]);
            num2 = Double.parseDouble(parts[2]);
        } catch (NumberFormatException e) {
            return "Error: Invalid expression";
        }

        String op = parts[1];
        switch (op) {
            case "+":
                return String.valueOf(num1 + num2);
            case "-":
                return String.valueOf(num1 - num2);
            case "*":
                return String.valueOf(num1 * num2);
            case "/":
                if (num2 == 0) {
                    return "Error: Division by zero";
                }
                return String.valueOf(num1 / num2);
            default:
                return "Error: Invalid expression";
        }
    }
}
