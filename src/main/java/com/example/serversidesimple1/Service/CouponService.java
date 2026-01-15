package com.example.serversidesimple1.Service;

//import com.example.serveresidesimple.Entites.Coupon;
//import com.example.serveresidesimple.Repositories.CouponRepository;
import com.example.serversidesimple1.Entites.Company;
import com.example.serversidesimple1.Entites.Coupon;
import com.example.serversidesimple1.Repositories.CouponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CouponService {
    private CouponRepository couponRepository;
    public CouponService(CouponRepository couponRepository){
        this.couponRepository=couponRepository;
    }
    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }

    public Optional<Coupon> getCouponById(int id) {
        return  couponRepository.findById(id);
    }
    public Coupon addCoupon(Coupon coupon) {
      //  if (!couponRepository.existsById(coupon.getId()))
            return couponRepository.save(coupon);
    }
    public Coupon updateCoupon(Coupon coupon){
        Coupon existing=couponRepository.findById(coupon.getId()).orElseThrow(()->new RuntimeException("coupon not found"));
        return couponRepository.save(coupon);
    }
    public boolean deleteCoupon(int id) {
        if (couponRepository.existsById(id)) {
            couponRepository.deleteById(id);

            return true;
        }
        return false;
    }

    boolean existsByName(String name){
        return couponRepository.existsByName(name);
    }
    //public Coupon updateCoupon(Coupon coupon) {return }
}