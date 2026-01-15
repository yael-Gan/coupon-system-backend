package com.example.serversidesimple1.Entites;

import jakarta.persistence.*;

import java.util.List;
@Entity
public class Company{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    @Embedded
    private  Credentional credentional;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "company")
    private List<Coupon> coupons;

    public Company(int id, String name, Credentional credentional, List<Coupon> coupons) {
        this.id = id;
        this.name = name;
        this.credentional = credentional;
        this.coupons = coupons;
    }

    @Override
    public String toString() {
        return "Company{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", credentional=" + credentional +
                ", coupons=" + coupons +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCredentional(Credentional credentional) {
        this.credentional = credentional;
    }

    public void setCoupons(List<Coupon> coupons) {
        this.coupons = coupons;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Credentional getCredentional() {
        return credentional;
    }

    public List<Coupon> getCoupons() {
        return coupons;
    }

    public Company() {
    }
}
