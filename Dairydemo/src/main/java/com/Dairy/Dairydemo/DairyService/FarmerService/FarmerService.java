package com.Dairy.Dairydemo.DairyService.FarmerService;

import com.Dairy.Dairydemo.DairyModel.Farmer;
import com.Dairy.Dairydemo.DairyRepository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FarmerService implements FarmerServiceinterface {

    @Autowired
    private FarmerRepository farmerRepository;

    @Override
    public Farmer createInService(Farmer farmer) {
        try {
            double milkInLiters =farmer.getMilk_dispatched();
            double total = milkInLiters * 50;
            farmer.setTotal_amount(String.valueOf(total));
        } catch (NumberFormatException e) {
            farmer.setTotal_amount("0");
        }
        return farmerRepository.save(farmer);
    }

    @Override
    public Optional<Farmer> getFarmerById(int farmerId) {
        return farmerRepository.findById(farmerId);
    }

    @Override
    public List<Farmer> getAllFarmer() {
        return farmerRepository.findAll();
    }
}
