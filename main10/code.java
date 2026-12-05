package SocketProject;
import java.net.*;
import java.io.*;
public class Client {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5000);

            System.out.println("Connected Successfully");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));

            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            BufferedReader kb = new BufferedReader(
                new InputStreamReader(System.in));

            System.out.print("Enter message: ");
            String msg = kb.readLine();

            out.println(msg);

            String reply = in.readLine();
            System.out.println("Client: " + reply);

            s.close();
            System.out.println("Socket Closed");
        }
        catch (UnknownHostException e) {
            System.out.println("Invalid host name");
        }
        catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");
        }
        catch (Exception e) {
            System.out.println("Connection Error");
        }

        System.out.println("==========================");
        System.out.println("NAME:YUVASRI.S");
        System.out.println("REG.NO:2117250020534");
        System.out.println("==========================");
    }
}

