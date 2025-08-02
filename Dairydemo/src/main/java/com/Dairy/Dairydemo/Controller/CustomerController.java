package com.Dairy.Dairydemo.Controller;

import com.Dairy.Dairydemo.DairyModel.Customer;
import com.Dairy.Dairydemo.DairyService.CustomerService.CustomerService;
import com.Dairy.Dairydemo.DairyModel.MilkRateRequest;
import com.Dairy.Dairydemo.DairyModel.MilkRateResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customer")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/create")
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/getbyid/{id}")
    public Customer getById(@PathVariable("id") Integer id) {
        return customerService.getById(id);
    }

    @GetMapping("/getall")
    public List<Customer> getAll() {
        return customerService.getAll();
    }

    @PutMapping("/update/{id}")
    public Customer updateCustomer(@PathVariable("id") Integer id, @RequestBody Customer updatedCustomer) {
        return customerService.updateCustomer(id, updatedCustomer);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable("id") Integer id) {
        customerService.deleteCustomer(id);
        return "Customer with ID " + id + " deleted successfully.";
    }

    @PostMapping("/calculate-snf-price")
    public MilkRateResponse calculateSnfAndPrice(@RequestBody MilkRateRequest request) {
        double clr = request.getClr();
        double fat = request.getFat();
        double snf = customerService.calculateSnf(clr, fat);
        double price = customerService.calculatePrice(clr, fat);
        return new MilkRateResponse(clr, fat, snf, price);
    }
}
