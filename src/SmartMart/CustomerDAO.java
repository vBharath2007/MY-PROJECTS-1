package SmartMart;

import java.sql.*;
import java.util.Scanner;

public class CustomerDAO {

    Scanner sc = new Scanner(System.in);

    // Add Customer
    public void addCustomer() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO Customers(customer_name, phone, email, city) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.print("Enter Customer Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Phone: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Email: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter City: ");
            ps.setString(4, sc.nextLine());

            ps.executeUpdate();

            System.out.println("Customer Added Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View All Customers
    public void viewCustomers() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM Customers";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\nID\tName\tPhone\tEmail\tCity");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("customer_id") + "\t" +
                        rs.getString("customer_name") + "\t" +
                        rs.getString("phone") + "\t" +
                        rs.getString("email") + "\t" +
                        rs.getString("city"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Customer
    public void searchCustomer() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            String sql = "SELECT * FROM Customers WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID : " + rs.getInt("customer_id"));
                System.out.println("Name : " + rs.getString("customer_name"));
                System.out.println("Phone : " + rs.getString("phone"));
                System.out.println("Email : " + rs.getString("email"));
                System.out.println("City : " + rs.getString("city"));
            } else {
                System.out.println("Customer Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update Customer
    public void updateCustomer() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New City: ");
            String city = sc.nextLine();

            String sql = "UPDATE Customers SET city=? WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, city);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Customer Updated Successfully!");
            else
                System.out.println("Customer Not Found!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Customer
    public void deleteCustomer() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Customer ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM Customers WHERE customer_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Customer Deleted Successfully!");
            else
                System.out.println("Customer Not Found!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}