package com.Dairy.Dairydemo.DairyRepository;

import com.Dairy.Dairydemo.DairyModel.Owner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface OwnerRepository extends JpaRepository<Owner, Integer> {
}
