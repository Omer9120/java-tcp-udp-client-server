import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculatorTCPServer {
    public static void main(String[] args) {
        int port = 9090;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);

            try (Socket clientSocket = serverSocket.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

                System.out.println("Client is Connected to the server");
                Double lastAns = null;

                String expression;
                while ((expression = in.readLine()) != null) {
                    if (expression.equalsIgnoreCase("exit") || expression.equalsIgnoreCase("close")) {
                        System.out.println("Client requested to close connection.");
                        break;
                    }

                    System.out.println("Received expression: " + expression);
                    String[] parts = expression.split(" ", -1);

                    if (parts.length != 3) {
                        out.println("Error: Invalid expression");
                        continue;
                    }

                    Double num1 = parseOperand(parts[0], lastAns);
                    Double num2 = parseOperand(parts[2], lastAns);

                    if (num1 == null || num2 == null) {
                        if ((parts[0].equalsIgnoreCase("ANS") || parts[2].equalsIgnoreCase("ANS")) && lastAns == null) {
                            out.println("Error: No previous result");
                        } else {
                            out.println("Error: Invalid expression");
                        }
                        continue;
                    }

                    String op = parts[1];
                    double result;

                    switch (op) {
                        case "+":
                            result = num1 + num2;
                            break;
                        case "-":
                            result = num1 - num2;
                            break;
                        case "*":
                            result = num1 * num2;
                            break;
                        case "/":
                            if (num2 == 0) {
                                out.println("Error: Division by zero");
                                continue;
                            }
                            result = num1 / num2;
                            break;
                        default:
                            out.println("Error: Invalid expression");
                            continue;
                    }

                    lastAns = result;
                    out.println(String.valueOf(result));
                }

                System.out.println("Client disconnected.");
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }

    private static Double parseOperand(String token, Double lastAns) {
        if (token.equalsIgnoreCase("ANS")) {
            return lastAns;
        }
        try {
            return Double.parseDouble(token);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}