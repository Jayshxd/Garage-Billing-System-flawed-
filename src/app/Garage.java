package app;

import entities.Customer;
import services.BillingServices;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Garage {


    public static void main(String[] args) throws SQLException {
        BillingServices billingServices=new BillingServices();
        Scanner sc=new Scanner(System.in);
        while(true){
            System.out.println("1.Add Customer\n2. Generate invoice\n3. View Invoices\n4. Exit");
            int choice=sc.nextInt();
            sc.nextLine();
            switch (choice){
                case 1:
                    System.out.print("Enter Customer Name : ");
                    String customer_name=sc.nextLine();
                    System.out.println();
                    System.out.print("Enter Customer Phone Number : ");
                    String phone_number=sc.nextLine();
                    System.out.println();
                    billingServices.customerService.addCustomer(new Customer(0,customer_name,phone_number));
                    break;

                case 2:
                    System.out.print("Enter customer id : ");
                    int customer_id=sc.nextInt();
                    sc.nextLine();
                    System.out.println();
                    System.out.print("Enter vehicle id : ");
                    int vehicle_id=sc.nextInt();
                    sc.nextLine();
                    System.out.println();
                    System.out.print("Enter number of services : ");
                    int n=sc.nextInt();
                    sc.nextLine();
                    System.out.println();
                    List<Integer> services=new ArrayList<>();
                    for(int i=0;i<n;i++){
                        System.out.print("Enter service id : ");
                        services.add(sc.nextInt());
                    }
                    billingServices.createInvoice(customer_id,vehicle_id,services);
                    break;
                case 3:
                    billingServices.showInvoices();
                    break;
                case 4:
                    System.exit(0);
                    System.out.println("Goodbye!");
                    break;
                    default:
                        System.out.println("Invalid choice");
            }
        }

    }
}
