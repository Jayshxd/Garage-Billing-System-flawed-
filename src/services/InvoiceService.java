package services;

import config.DbConfig;
import entities.Invoice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {


    public void addInvoice(Invoice invoice) throws SQLException {
        Connection con = DbConfig.getConnection();
        PreparedStatement ps = con.prepareStatement("insert into invoice(customer_id,vehicle_id,service_id)values(?,?,?)");
        ps.setInt(1, invoice.getId());
        ps.setInt(2,invoice.getCustomer_id());
        ps.setInt(3,invoice.getVehicle_id());
        ps.executeUpdate();
        ps.close();
        con.close();

    }    public List<Invoice> getAllInvoices() throws SQLException {
        List<Invoice> invoices = new ArrayList<>();
        Connection con = DbConfig.getConnection();
        PreparedStatement ps = con.prepareStatement("select * from invoice");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            invoices.add(new Invoice(rs.getInt("id"),
                    rs.getInt("customer_id"),
                    rs.getInt("vehicle_id"),
                    rs.getInt("service_id")));
        }
        return invoices;
    }


}
