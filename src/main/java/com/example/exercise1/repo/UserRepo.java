package com.example.exercise1.repo;

import com.example.exercise1.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
//<Model,ModelPrimaryKeyDatatype>
public interface UserRepo extends JpaRepository <UserModel,Integer> {

    @Query(value = "SELECT * FROM user_model WHERE id=?1", nativeQuery = true)
    UserModel getUserById(Integer userId);

}
