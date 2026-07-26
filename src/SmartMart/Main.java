package SmartMart;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CustomerDAO customer = new CustomerDAO();

        while (true) {

            System.out.println("\n==============================");
            System.out.println(" SMARTMART MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    customer.addCustomer();
                    break;

                case 2:
                    customer.viewCustomers();
                    break;

                case 3:
                    customer.searchCustomer();
                    break;

                case 4:
                    customer.updateCustomer();
                    break;

                case 5:
                    customer.deleteCustomer();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }

    }

}