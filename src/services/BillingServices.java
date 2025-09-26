package services;

import entities.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingServices {
    public CustomerService customerService = new CustomerService();
    public InvoiceService invoiceService = new InvoiceService();

    public void createInvoice(int customerId, int vehicleId, List<Integer> serviceIds) throws SQLException {
        for(Integer serviceId : serviceIds){
            invoiceService.addInvoice(new Invoice(0,customerId,vehicleId,serviceId));
        }
        System.out.println("Invoice created successfully");

    }

    public void showInvoices() throws SQLException {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        for(Invoice invoice:invoices){
            System.out.println(invoice);
        }
    }
}
