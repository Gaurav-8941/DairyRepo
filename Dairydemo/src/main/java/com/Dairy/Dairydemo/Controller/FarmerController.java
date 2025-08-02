package com.Dairy.Dairydemo.Controller;

import com.Dairy.Dairydemo.DairyModel.Farmer;
import com.Dairy.Dairydemo.DairyService.FarmerService.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/farmer")
@CrossOrigin(origins = "*")
public class FarmerController {
    @Autowired
    FarmerService farmerService;
    @PostMapping("/create")
    public Farmer createFarmer(@RequestBody Farmer farmer)
    {
        return farmerService.createInService(farmer);
    }
    @GetMapping("/get_by_id/{FarmerId}")
    public Optional<Farmer> getFarmerById(@PathVariable("FarmerId") Integer FarmerId)
    {
        return farmerService.getFarmerById(FarmerId);
    }
    @GetMapping("/get_all")
    public List<Farmer> getAllFarmer()
    {
        return farmerService.getAllFarmer();
    }
}
