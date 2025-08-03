package com.ms.User.Service.repositories;

import com.ms.User.Service.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,String> {

    //custom method to find user by property email
   // User findByEmail(String email);

   // @Query(nativeQuery = true,name="SELECT * FROM User WHERE email=:email AND name LIKE 's%'")
    List<User> findByEmailAndNameStartsWith(@Param("email") String email,String s);
}
