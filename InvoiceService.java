package service;

import Conifg.DbConfig;
import Entity.Customers;
import Entity.Invoice;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InvoiceService {


    public void addInvoice(Invoice invoice) throws SQLException{
        Connection conn= DbConfig.getConnection();
        PreparedStatement ps=conn.prepareStatement("Insert into invoices(customer_id,vehicle_id,service_id) Values(?,?,?)");
        ps.setInt(1,invoice.getCustomer_id());
        ps.setInt(1,invoice.getVehicle_id());
        ps.setInt(1,invoice.getService_id());
        ps.execute();
        ps.close();

        conn.close();
    }
    public List<Invoice> getAllInvoices() throws SQLException{
        List<Invoice> list=new ArrayList<>();
        Connection conn=DbConfig.getConnection();
        Statement st= conn.createStatement();
        ResultSet rs = st.executeQuery("Select * from invoices");
        while(rs.next()){
            list.add(new Invoice(rs.getInt("customer_id") ,rs.getInt("vehicle_id"),rs.getInt("service_id")));
        }
        return list;
    }

}
