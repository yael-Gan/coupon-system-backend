package com.example.serversidesimple1.Entites;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

enum Category {FOOD, ELECTRONIC,RESTAURANT,VACATION,OTHER}

@Entity
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private float discount;
    private int amount;
    @Enumerated(EnumType.STRING)
    private Category category;
    private LocalDate expiryDate;
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    public Coupon(int id, String name, String description, float discount, int amount, Category category, LocalDate expiryDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.discount = discount;
        this.amount = amount;
        this.category = category;
        this.expiryDate = expiryDate;
    }

    public Coupon() {
    }

    @Override
    public String toString() {
        return "Coupon{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", discount=" + discount +
                ", amount=" + amount +
                ", category=" + category +
                ", expiryDate=" + expiryDate +
                '}';
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setDiscount(float discount) {
        this.discount = discount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public float getDiscount() {
        return discount;
    }

    public int getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coupon coupon = (Coupon) o;
        return id == coupon.id && Float.compare(discount, coupon.discount) == 0 && amount == coupon.amount && Objects.equals(name, coupon.name) && Objects.equals(description, coupon.description) && category == coupon.category && Objects.equals(expiryDate, coupon.expiryDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, discount, amount, category, expiryDate);
    }
}
