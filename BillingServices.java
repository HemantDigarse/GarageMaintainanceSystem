package service;

import Entity.Invoice;

import java.sql.SQLException;
import java.util.List;

public class BillingServices {
    public CustomerServices customerServices=new CustomerServices();

    public InvoiceService invoiceService=new InvoiceService();

    public void createInvoice(int customer_id, int vehicle_id, List<Integer> serviceIds) throws SQLException {
        for(int serviceId:serviceIds){
            invoiceService.addInvoice(new Invoice(0,customer_id,vehicle_id));
        }

        System.out.println("Invoice genrated");

    }

    public void showALlInvoices() throws SQLException{
        List<Invoice> invoices= invoiceService.getAllInvoices();
        for(Invoice invoice:invoices){
            System.out.println(invoice);
        }
    }
}
