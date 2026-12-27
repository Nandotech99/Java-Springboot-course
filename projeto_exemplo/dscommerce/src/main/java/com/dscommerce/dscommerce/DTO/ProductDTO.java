package com.dscommerce.dscommerce.DTO;


import com.dscommerce.dscommerce.Entities.Product;

public class ProductDTO {

    private Long id;

    private String name;

    private String description;

    private double price;

    private String imgUrl;

    public ProductDTO() {
    }

    public ProductDTO(Long id, String name, String description, double price, String imgUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgUrl = imgUrl;
    }

     /*
     CONSTRUTOR PARA RECEBER UM OBJETO PRODUCT E
     CONVERTER ELE PARA ProductDTO
     */
    public ProductDTO(Product x) {
        id = x.getId();
        name = x.getName();
        description = x.getDescription();
        price = x.getPrice();
        imgUrl = x.getImgUrl();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public String getImgUrl() {
        return imgUrl;
    }

}
