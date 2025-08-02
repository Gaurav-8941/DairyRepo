package com.Dairy.Dairydemo.Controller;

import com.Dairy.Dairydemo.DairyModel.Owner;
import com.Dairy.Dairydemo.DairyService.OwnerService.OwnerInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@RestController
@RequestMapping("/owner")
@CrossOrigin(origins = "*")
public class OwnerController
{   @Autowired
    private OwnerInterface ownerInterface;
    @PostMapping("/create")
    public Owner createOwner(@RequestBody Owner owner)
    {
        return ownerInterface.saveOwner(owner);
    }
    @GetMapping("/id/{id}")
    public Optional<Owner> getOwnerById(@PathVariable("id") Integer id)
    {
        return ownerInterface.findById(id);
    }

    @GetMapping("/get_all")
    public List<Owner> getOwnerAll()
    {
        return ownerInterface.findAll();
    }
}
