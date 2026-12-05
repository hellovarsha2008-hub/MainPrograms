package eleven;

import java.rmi.*;
import java.rmi.registry.*;
import java.rmi.server.*;
import java.util.*;
import java.util.concurrent.*;

public class RMIClient {

    static Scanner sc = new Scanner(System.in);
    static RemoteInterface obj;

    static void connect() throws Exception {
        obj = (RemoteInterface) Naming.lookup(
                "rmi://localhost:1099/TaskServer");
    }

    static void details() {
        System.out.println("~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name: VARSHA S.S");
        System.out.println("Register No: 2117250020494");
        System.out.println("~~~~~~~~~~~~~~~~~~~~");
        System.out.println("Name: Thulasi.M");
        System.out.println("Register No: 2117250020486");
        System.out.println("~~~~~~~~~~~~~~~~~~~~");
    }

    static void send(String id, int duration) {
        try {
            System.out.println(id + ": Request sent");

            long start = System.currentTimeMillis();

            String result = obj.processRequest(id, duration);

            long end = System.currentTimeMillis();

            System.out.println(id + ": " + result);
            System.out.println("Response Time: "
                    + (end - start) + " ms");

            details();

        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }

    static void runClients(int count, int[] durations,
            String[] ids) throws Exception {

        ExecutorService pool =
                Executors.newFixedThreadPool(count);

        long start = System.currentTimeMillis();

        for (int i = 0; i < count; i++) {
            final String id = ids[i];
            final int duration = durations[i];

            pool.submit(() -> send(id, duration));
        }

        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.HOURS);

        long end = System.currentTimeMillis();

        System.out.println("----------------------------");
        System.out.println("Total Execution Time: "
                + (end - start) + " ms");
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        // Individual client execution

        if (args.length >= 2) {
            try {
                connect();

                String id = args[0];
                int duration = Integer.parseInt(args[1]);

                send(id, duration);

            } catch (Exception e) {
                System.out.println("Client Error: " + e);
            }
            return;
        }

        // Choice-based menu

        while (true) {

            System.out.println("\n================================");
            System.out.println("         CLIENT LAPTOP");
            System.out.println("================================");
            System.out.println("1. Normal Test - 5 Clients");
            System.out.println("2. Single Client");
            System.out.println("3. No Client Request");
            System.out.println("4. Large Load - 50 Clients");
            System.out.println("5. Client Before Server");
            System.out.println("6. Server Restart and Rebind");
            System.out.println("7. Long Running Task");
            System.out.println("8. Same Client ID - 3 Clients");
            System.out.println("9. Registry Port Conflict");
            System.out.println("10. Mixed Task Durations");
            System.out.println("0. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            try {

                switch (choice) {

                case 1:
                    connect();
                    System.out.println("TEST CASE 1: NORMAL TEST");

                    runClients(5,
                            new int[]{2000, 2000, 2000, 2000, 2000},
                            new String[]{"Client-1", "Client-2",
                                    "Client-3", "Client-4", "Client-5"});
                    break;

                case 2:
                    connect();
                    System.out.println("TEST CASE 2: SINGLE CLIENT");

                    runClients(1,
                            new int[]{2000},
                            new String[]{"Client-1"});
                    break;

                case 3:
                    System.out.println("TEST CASE 3: NO CLIENTS");
                    System.out.println("No requests sent.");
                    System.out.println("Server remains idle.");
                    break;

                case 4:
                    connect();
                    System.out.println("TEST CASE 4: LARGE LOAD");

                    int[] d = new int[50];
                    String[] ids = new String[50];

                    for (int i = 0; i < 50; i++) {
                        d[i] = 1000;
                        ids[i] = "Client-" + (i + 1);
                    }

                    runClients(50, d, ids);
                    break;

                case 5:
                    System.out.println(
                            "TEST CASE 5: CLIENT BEFORE SERVER");

                    try {
                        Naming.lookup(
                                "rmi://localhost:1099/TaskServer");

                        System.out.println("Server is available.");

                    } catch (Exception e) {
                        System.out.println(
                                "Expected Error: Server unavailable.");
                        System.out.println(e);
                    }
                    break;

                case 6:
                    System.out.println(
                            "TEST CASE 6: SERVER RESTART AND REBIND");

                    System.out.println("Stop the running server.");
                    System.out.println("Restart RMIServer.java.");
                    System.out.println(
                            "Press Enter after server restarts.");

                    sc.nextLine();
                    sc.nextLine();

                    connect();

                    System.out.println(
                            "New TaskServer binding connected.");
                    break;

                case 7:
                    connect();
                    System.out.println(
                            "TEST CASE 7: LONG RUNNING TASK");

                    runClients(1,
                            new int[]{10000},
                            new String[]{"Client-Long"});
                    break;

                case 8:
                    connect();
                    System.out.println(
                            "TEST CASE 8: SAME CLIENT ID");

                    runClients(3,
                            new int[]{2000, 2000, 2000},
                            new String[]{"Client-A", "Client-A",
                                    "Client-A"});
                    break;

                case 9:
                    System.out.println(
                            "TEST CASE 9: REGISTRY PORT CONFLICT");

                    try {
                        Registry r =
                                LocateRegistry.createRegistry(1099);

                        System.out.println(
                                "No port conflict detected.");

                        UnicastRemoteObject.unexportObject(r, true);

                    } catch (Exception e) {
                        System.out.println(
                                "Expected Port Conflict Detected!");
                        System.out.println(e);
                    }
                    break;

                case 10:
                    connect();
                    System.out.println(
                            "TEST CASE 10: MIXED TASK DURATIONS");

                    runClients(5,
                            new int[]{500, 1000, 1500, 2000, 3000},
                            new String[]{"Client-1", "Client-2",
                                    "Client-3", "Client-4", "Client-5"});
                    break;

                case 0:
                    System.out.println("Client Laptop Closed.");
                    return;

                default:
                    System.out.println("Invalid Choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
        }
    }
}
