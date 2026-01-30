package com.coding.repo;

import com.coding.entity.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CityRepo extends JpaRepository<CityEntity, Long> {

    public List<CityEntity> findByStateStateId(Long stateId);

}
