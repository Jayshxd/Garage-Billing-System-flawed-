package services;

import config.DbConfig;
import entities.Customer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CustomerService {

    public void addCustomer(Customer customer) throws SQLException {
        Connection con = DbConfig.getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO customers(name,contact) VALUES (?,?)");
        ps.setString(1, customer.getName());
        ps.setString(2,customer.getPhone());
        ps.executeUpdate();
        ps.close();
        con.close();
    }

    public List<Customer> getAllCustomers() throws SQLException {
        List<Customer> customers = new ArrayList<>();
        Connection con = DbConfig.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM customers");
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            customers.add(new Customer(rs.getInt("id"), rs.getString("name"), rs.getString("contact")));

        }
        return customers;
    }
}
