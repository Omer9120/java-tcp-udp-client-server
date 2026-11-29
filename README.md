# Java TCP & UDP Client-Server

Two client-server applications in Java that demonstrate the difference between reliable (TCP) and connectionless (UDP) communication. Built as part of an Advanced OOP & Java course.

## Projects

### 1. TCP Calculator (port 9090)

A server that evaluates simple arithmetic expressions sent by a client.

- Supports `+`, `-`, `*`, `/` in the format `num operator num` (e.g. `10 + 5`)
- **`ANS` support:** the server stores the last successful result for the current connection, so the client can send `ANS * 2`
- State is per connection: a new connection starts with no stored result
- A failed calculation does not overwrite the stored result
- Error handling:
  - `Error: Division by zero`
  - `Error: Invalid expression`
  - `Error: No previous result` (when `ANS` is used before any successful calculation)
- The client keeps sending expressions until the user types `exit`

**Classes:** `CalculatorTCPServer`, `CalculatorTCPClient`

### 2. UDP Quote Server (port 8080)

A server that returns a random quote each time a client sends `GET`.

- Uses `DatagramSocket` and `DatagramPacket`
- Server holds a list of quotes and picks one at random per request
- Client can send as many requests as it wants; `exit` ends the session

**Classes:** `QuoteUDPServer`, `QuoteUDPClient`

## Example (TCP calculator)

```
Enter expression: 10 + 5
10 + 5 = 15.0
Enter expression: ANS * 2
ANS * 2 = 30.0
Enter expression: 2 / 0
2 / 0 = Error: Division by zero
Enter expression: ANS + 1
ANS + 1 = 31.0
```

## How to run

The project is an Eclipse Java project.

1. Clone the repository and import it into Eclipse (**File → Import → Existing Projects into Workspace**).
2. Run the server class first (`CalculatorTCPServer` or `QuoteUDPServer`).
3. Run the matching client class in a second console.

Both clients connect to `localhost`.

## What I learned

- How TCP connections work (listening socket, accepting clients, per-connection state)
- How UDP differs: no connection, each packet stands alone, no delivery guarantee
- Socket lifecycle, port binding, and request/response flow
- Input validation and error handling on the server side

## Notes

The TCP server handles one client at a time (no concurrent clients), as the assignment required.
