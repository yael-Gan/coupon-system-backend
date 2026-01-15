package com.example.serversidesimple1.Entites;

import jakarta.persistence.*;

import java.util.List;
import java.util.Objects;

@Entity
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int age;
    private Credentional credentional;
    @ManyToMany
    private List<Coupon>_coupons;
    public Customer() {
    }

    public Customer(int id, String name, int age, Credentional credentional, List<Coupon> _coupons) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.credentional=credentional;
        this._coupons = _coupons;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setCredentional(Credentional credentional){this.credentional=credentional; }
    public Credentional getCredentional(){return  credentional;}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public List<Coupon> getCoupons() {
        return _coupons;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", _coupons=" + _coupons +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return id == customer.id && age == customer.age && Objects.equals(name, customer.name) && Objects.equals(_coupons, customer._coupons);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, age, _coupons);
    }

    public void set_coupons(List<Coupon> _coupons) {
        this._coupons = _coupons;
    }
}
