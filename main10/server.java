package SocketProject;
import java.net.*;
import java.io.*;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5000);
            System.out.println("Server Started");

            while (true) {
                Socket s = ss.accept();
                System.out.println("Client Connected");

                BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));

                PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                String msg = in.readLine();
                System.out.println("Received: " + msg);

                out.println("Reply: Welcome Client");

                s.close();
                System.out.println("Connection Closed");

                System.out.println("==========================");
                System.out.println("NAME:VARSHA S S");
                System.out.println("REG.NO:2117250020494");
                System.out.println("==========================");
            }
        }
        catch (BindException e) {
            System.out.println("Port is already in use");
        }
        catch (Exception e) {
            System.out.println("Server Error");
        }

        System.out.println("==========================");
        System.out.println("NAME:VARSHA S.S");
        System.out.println("REG.NO:2117250020494");
        System.out.println("==========================");
    }
}
