package com.coding.repo;

import com.coding.entity.StateEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StateRepo extends JpaRepository <StateEntity, Long>{

    public List<StateEntity> findByCountryCountryId(Long countryId);
}
