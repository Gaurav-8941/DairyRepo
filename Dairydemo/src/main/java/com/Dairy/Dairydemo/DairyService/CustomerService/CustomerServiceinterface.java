package com.Dairy.Dairydemo.DairyService.CustomerService;

import com.Dairy.Dairydemo.DairyModel.Customer;
import java.util.List;

public interface CustomerServiceinterface {
    Customer createCustomer(Customer customer);
    Customer getById(Integer id);
    List<Customer> getAll();
    Customer updateCustomer(Integer id, Customer updatedCustomer);
    void deleteCustomer(Integer id);

    double calculateSnf(double clr, double fat);
    double calculatePrice(double clr, double fat);
}


