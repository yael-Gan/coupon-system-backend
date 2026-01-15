package com.example.serversidesimple1.Repositories;

import com.example.serversidesimple1.Entites.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findAllByOrderByNameAsc();
    @Query("SELECT c FROM Customer c WHERE c.credentional.email = :email AND c.credentional.password = :password")
    Optional<Customer> findByEmailAndPassword(@Param("email") String email, @Param("password") String password);

    //Optional<Customer>findByEmailAndPassword(String email,String password);

}
