package com.example.serversidesimple1.Repositories;


import com.example.serversidesimple1.Entites.Coupon;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface CouponRepository extends JpaRepository <Coupon, Integer> {
    boolean existsByName(String name);
    List<Coupon> findByNameContaining(String name);

    @Transactional
    @Modifying
    @Query("DELETE FROM Coupon c WHERE c.expiryDate = :date")
    void deleteCouponByExpiryDate(@Param("date") LocalDate date);

    @Query("SELECT COUNT(c) FROM Coupon c")
    long getNumOfCoupons();


    @Query("SELECT c FROM Coupon c WHERE c.expiryDate BETWEEN :startDate AND :endDate")
    List<Coupon> getCouponsValidNextWeek(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

}

