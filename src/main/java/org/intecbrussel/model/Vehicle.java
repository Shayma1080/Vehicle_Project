package org.intecbrussel.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles", uniqueConstraints = {@UniqueConstraint(columnNames = {"license_plate"})}) //alles vor license_plate wordt unique
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "brand")
    private String brand;

    @Column(name = "model")
    private String model;

    @Column(name= "license_plate") // je kan ook hier toevoegen , unique = true om variable unique te maken
    // maar dan moet je boven @UniqueConstraint niet gebruiken 2 keer mag niet oorzaakt problemen
    private String licensePlate;

    @Column(name = "year")
    private int year;

    public Vehicle() {}

    public Vehicle(String brand, String model, String licensePlate, int year) {
        this.brand = brand;
        this.model = model;
        this.licensePlate = licensePlate;
        this.year = year;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
