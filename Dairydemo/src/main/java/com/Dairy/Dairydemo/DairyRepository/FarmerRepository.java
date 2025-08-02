package com.Dairy.Dairydemo.DairyRepository;
import com.Dairy.Dairydemo.DairyModel.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Integer> {

}
