package ENTITY;

import jakarta.persistence.*;

@Entity
@Table(name = "PRODUCT", schema = "APP")
public class Product {

    @Id
    @Column(name = "PRODUCT_ID")
    private Long id;

    @Column(name = "PURCHASE_COST")
    private double purchaseCost;

    @Column(name = "DESCRIPTION")
    private String description;

    public Long getId() { return id; }
    public double getPurchaseCost() { return purchaseCost; }
    public String getDescription() { return description; }

    public void setId(Long id) { this.id = id; }
    public void setPurchaseCost(double purchaseCost) { this.purchaseCost = purchaseCost; }
    public void setDescription(String description) { this.description = description; }
}