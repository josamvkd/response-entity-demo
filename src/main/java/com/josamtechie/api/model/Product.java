package com.josamtechie.api.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;



@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="PRODUCT_TBL")
public class Product
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Description is required")
    private String description;
    @Positive(message = "Price must be positive")
    private double price;
    @Min(value = 0, message = "Stock cannot be negative")
    private int stock;

    public Product(String name, String description, double price, int stock)
    {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }
}


