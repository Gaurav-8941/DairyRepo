package com.Dairy.Dairydemo.DairyService.OwnerService;

import com.Dairy.Dairydemo.DairyModel.Owner;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public interface OwnerInterface {
    Owner saveOwner(Owner owner);

    Optional<Owner> findById(Integer cusid);

    List<Owner> findAll();
}
