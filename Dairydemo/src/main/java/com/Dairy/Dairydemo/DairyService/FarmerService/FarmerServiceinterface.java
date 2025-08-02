package com.Dairy.Dairydemo.DairyService.FarmerService;


import com.Dairy.Dairydemo.DairyModel.Farmer;

import java.util.List;
import java.util.Optional;

public interface FarmerServiceinterface {
    Farmer createInService(Farmer farmer);

    Optional<Farmer> getFarmerById(int FarmerId);

    List<Farmer> getAllFarmer();
}
