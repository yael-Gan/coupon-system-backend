package com.example.serversidesimple1.Repositories;


import com.example.serversidesimple1.Entites.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Integer> {

    @Query("SELECT c FROM Company c WHERE c.credentional.email = :email AND c.credentional.password = :password")
    Optional<Company> findByEmailAndPassword(@Param("email") String email, @Param("password") String password);

    @Query("SELECT c FROM Company c JOIN c.coupons cp GROUP BY c ORDER BY COUNT(cp) DESC")
    Optional<Company> findCompanyWithMaxCoupons();
    @Query("SELECT c FROM Company c WHERE c.credentional.email = :email")
    Optional<Company> findByEmail(@Param("email") String email);

}

