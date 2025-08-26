package com.example.User.Management.Repo;

import com.example.User.Management.Entity.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepo extends JpaRepository<CountryEntity ,Integer> {

}
