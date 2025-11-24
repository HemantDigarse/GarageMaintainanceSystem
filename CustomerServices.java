package service;

import Conifg.DbConfig;
import Entity.Customers;

import javax.swing.plaf.nimbus.State;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerServices {
    public void addCustomer(Customers customer) throws SQLException {
        Connection conn=DbConfig.getConnection();
        PreparedStatement ps=conn.prepareStatement("Insert into customers(name,phone) Values(?,?)");
        ps.setString(1,customer.getName());
        ps.setString(2,customer.getPhone());
        ps.execute();
        ps.close();

        conn.close();


    }

    public List<Customers> getAllCustomers() throws SQLException{
        List<Customers> list=new ArrayList<>();
        Connection conn=DbConfig.getConnection();
        Statement st= conn.createStatement();
        ResultSet rs = st.executeQuery("Select * from customers");
        while(rs.next()){
            list.add(new Customers(rs.getInt("id") ,rs.getString("name"),rs.getString("phone")));
        }
        return list;
    }
}
