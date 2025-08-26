package com.example.User.Management.Repo;

import com.example.User.Management.Entity.StateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StateRepo extends JpaRepository<StateEntity,Integer> {

    public List<StateEntity> findByCountryCountryId(Integer countryId);
}
