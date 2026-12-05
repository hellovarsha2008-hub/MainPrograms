package eleven;

import java.rmi.*;
import java.rmi.server.*;

public class Implementation extends UnicastRemoteObject
        implements RemoteInterface {

    public Implementation() throws RemoteException {
        super();
    }

    @Override
    public String processRequest(String clientId, int duration)
            throws RemoteException {

        System.out.println(Thread.currentThread().getName()
                + " Processing " + clientId);

        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RemoteException("Task interrupted", e);
        }

        return "Request completed";
    }
}
