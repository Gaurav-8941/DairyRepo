package com.Dairy.Dairydemo.DairyService.CustomerService;

import com.Dairy.Dairydemo.DairyModel.Customer;
import com.Dairy.Dairydemo.DairyRepository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;

@Service
public class CustomerService implements CustomerServiceinterface {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer createCustomer(Customer customer) {
        if(!customer.getName().matches("^[a-z,A-Z]{2,1009}+(\\s[a-zA-Z]{1,1009}+)*$")) {
            throw new IllegalArgumentException("Please Enter Entire name");
        }
        if (customer.getMob_no() == null || customer.getMob_no().trim().isEmpty()) {
            throw new IllegalArgumentException("Mobile number is required.");
        } else if (!customer.getMob_no().matches("\\d{10}")) {
            throw new IllegalArgumentException("Mobile number must be exactly 10 digits.");
        }
        if (customer.getAddress() == null || customer.getAddress().trim().isEmpty()) {
            throw new IllegalArgumentException("Address is required.");
        } else if (!customer.getAddress().matches("[a-zA-Z]{4,1000}")) {
            throw new IllegalArgumentException("Address must be between 5 and 100 characters.");
        }
        if (!customer.getLocation().matches("[a-zA-z]{1,45}")) {
            throw new IllegalArgumentException("Location is required.");
        }
        if (customer.getDate() == null) {
            throw new IllegalArgumentException("Date is required.");
        } else if (customer.getDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date cannot be in the future.");
        }
        if (customer.getToday_outstanding() == null) {
            throw new IllegalArgumentException("Today's outstanding is required.");
        } else {
            try {
                double todayOutstanding = Double.parseDouble(customer.getToday_outstanding());
                if (todayOutstanding < 0) {
                    throw new IllegalArgumentException("Today's outstanding must be zero or positive.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Today's outstanding must be a numeric value.");
            }
        }

        if (customer.getOverall_outstanding() == null) {
            throw new IllegalArgumentException("Overall outstanding is required.");
        } else {
            try {
                double overallOutstanding = Double.parseDouble(customer.getOverall_outstanding());
                if (overallOutstanding < 0) {
                    throw new IllegalArgumentException("Overall outstanding must be zero or positive.");
                }
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Overall outstanding must be a numeric value.");
            }
        }
        customer.setDate(LocalDate.now());
        return customerRepository.save(customer);
    }

    @Override
    public Customer getById(Integer id) {
        return customerRepository.findById(id).orElse(null);
    }

    @Override
    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer updateCustomer(Integer id, Customer updatedCustomer) {
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));

        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setAddress(updatedCustomer.getAddress());
        existingCustomer.setMob_no(updatedCustomer.getMob_no());
        existingCustomer.setDate(updatedCustomer.getDate());
        existingCustomer.setLocation(updatedCustomer.getLocation());
        existingCustomer.setToday_outstanding(updatedCustomer.getToday_outstanding());
        existingCustomer.setOverall_outstanding(updatedCustomer.getOverall_outstanding());

        return customerRepository.save(existingCustomer);
    }

    @Override
    public void deleteCustomer(Integer id) {
        customerRepository.deleteById(id);
    }

    @Override
    public double calculateSnf(double clr, double fat) {
        if (clr < 0 || fat < 0) {
            throw new IllegalArgumentException("CLR and FAT must be non-negative.");
        }
        return (clr / 4.0) + (0.21 * fat) + 0.36;
    }

    @Override
    public double calculatePrice(double clr, double fat) {
        double snf = calculateSnf(clr, fat);
        double price = (clr * 10 * 0.10) + (snf * 10 * 0.20);
        return Math.round(price * 100.0) / 100.0;
    }

}
