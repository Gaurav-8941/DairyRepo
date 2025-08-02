package com.Dairy.Dairydemo.DairyRepository;
import com.Dairy.Dairydemo.DairyModel.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
