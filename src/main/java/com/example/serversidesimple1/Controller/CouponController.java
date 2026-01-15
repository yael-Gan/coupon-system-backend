package com.example.serversidesimple1.Controller;


import com.example.serversidesimple1.Entites.Coupon;
import com.example.serversidesimple1.Service.CouponService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/coupons")
public class CouponController {
    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @GetMapping
    public List<Coupon> getAllCoupons(){
        return couponService.getAllCoupons();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Coupon> getCouponById(@PathVariable int id){
        Optional<Coupon>coupon=couponService.getCouponById(id);
        return coupon.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }
    @PostMapping
    public Coupon addCoupon(@RequestBody Coupon coupon){
        return couponService.addCoupon(coupon);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Coupon>updateCoupon(@PathVariable int id, @RequestBody Coupon coupon){
        coupon.setId(id);
        try{
            Coupon updatedCoupon = couponService.updateCoupon(coupon);
            return ResponseEntity.ok(updatedCoupon);
        }catch(RuntimeException e){
            return  ResponseEntity.notFound().build();
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteCoupon (@PathVariable int id){
        boolean deleted= couponService.deleteCoupon(id);
        return  deleted ? ResponseEntity.ok().build():ResponseEntity.notFound().build();
    }
}
