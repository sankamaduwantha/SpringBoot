package com.example.exercise1.repo;

import com.example.exercise1.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
//<Model,ModelPrimaryKeyDatatype>
public interface UserRepo extends JpaRepository <UserModel,Integer> {
}
