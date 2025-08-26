package com.example.User.Management.Repo;

import com.example.User.Management.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {

    public  UserEntity findByEmailAndPwd(String email,String pwd);

    public UserEntity findByEmail(String email);}
