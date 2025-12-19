package edu.mce.subhiksha.mobileshop.models;

public class Mobile {
    private Long id;
    private String brand;
    private String model;
    private Integer year_Launched;
    private Double price;

    public Mobile() {
    }

    public Mobile(Long id, String brand, String model, Integer year_Launched, Double price) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.year_Launched = year_Launched;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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

    public Integer getYear_Launched() {
        return year_Launched;
    }

    public void setYear_Launched(Integer year_Launched) {
        this.year_Launched = year_Launched;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return String.format("%-10d%-15s%-20s%-10d%-15.2f",
                this.id,this.brand,this.model,this.year_Launched,this.price);

    }
}
