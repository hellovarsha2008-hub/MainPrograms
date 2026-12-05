package record;
import java.sql.*;
import java.util.Scanner;
public class main11 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.print("Enter Database URL: ");
            String url = sc.nextLine().trim();

            System.out.print("Enter Username: ");
            String user = sc.nextLine().trim();

            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            System.out.print("Enter Table Name: ");
            String table = sc.nextLine().trim();

            Connection con = DriverManager.getConnection(url, user, pass);

            System.out.println("Database connected successfully!");

            Statement st = con.createStatement();

            String query = "SELECT * FROM " + table;

            ResultSet rs = st.executeQuery(query);

            boolean found = false;

            ResultSetMetaData md = rs.getMetaData();
            int count = md.getColumnCount();

            while (rs.next()) {
                found = true;

                for (int i = 1; i <= count; i++) {
                    System.out.println(md.getColumnName(i) + ": " + rs.getString(i));
                }

                System.out.println("-------------------");
            }

            if (!found) {
                System.out.println("No records found.");
            }

            rs.close();
            st.close();
            con.close();
        }

        catch (ClassNotFoundException e) {
            System.out.println("ClassNotFoundException: JDBC Driver not available.");
        }

        catch (SQLSyntaxErrorException e) {

            String msg = e.getMessage();

            if (msg != null && msg.contains("Unknown database")) {
                System.out.println("Connection failed / Unknown database error.");
            }
            else if (msg != null && msg.contains("doesn't exist")) {
                System.out.println("SQL Exception: Table doesn't exist.");
            }
            else {
                System.out.println("SQLSyntaxErrorException: SQL query contains a syntax error.");
            }
        }

        catch (SQLException e) {

            String msg = e.getMessage();

            if (msg != null && msg.contains("Access denied")) {
                System.out.println("Authentication failed / Access denied error.");
            }
            else if (msg != null && msg.contains("Communications link failure")) {
                System.out.println("Unable to connect to database.");
            }
            else if (msg != null && msg.contains("doesn't exist")) {
                System.out.println("SQL Exception: Table doesn't exist.");
            }
            else if (msg != null && msg.contains("cannot issue statements that do not produce result sets")) {
                System.out.println("SQLSyntaxErrorException: SQL query contains a syntax error.");
            }
            else {
                System.out.println("Database Error: " + msg);
            }
        }

        finally {
            System.out.println("==========================");
            System.out.println("NAME:VARSHA S S");
            System.out.println("REG.NO:2117250020494");
            System.out.println("==========================");

            sc.close();
        }
    }
}
