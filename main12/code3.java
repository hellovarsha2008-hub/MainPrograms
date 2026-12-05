package eleven;

import java.rmi.*;
import java.rmi.registry.*;

public class RMIServer {

    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);

            RemoteInterface obj = new Implementation();

            Naming.rebind(
                    "rmi://localhost:1099/TaskServer", obj);

            System.out.println("RMI Server is running...");
            System.out.println("~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: Thulasi.M");
            System.out.println("Register No: 2117250020486");
            System.out.println("~~~~~~~~~~~~~~~~~~~~");
            System.out.println("Name: VARSHA S.S");
            System.out.println("Register No: 2117250020494");
            System.out.println("~~~~~~~~~~~~~~~~~~~~");

        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}
