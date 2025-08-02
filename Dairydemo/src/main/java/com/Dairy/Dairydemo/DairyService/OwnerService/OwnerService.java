package com.Dairy.Dairydemo.DairyService.OwnerService;

import com.Dairy.Dairydemo.DairyModel.Owner;
import com.Dairy.Dairydemo.DairyRepository.OwnerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class OwnerService implements OwnerInterface {

    @Autowired
    private OwnerRepository ownerRepository;

    @Override
    public Owner saveOwner(Owner owner) {
        return ownerRepository.save(owner);
    }

    @Override
    public Optional<Owner> findById(Integer cusid)
    {
        return ownerRepository.findById(cusid);
    }
    @Override
    public List<Owner> findAll() {
        return ownerRepository.findAll();
    }
}
