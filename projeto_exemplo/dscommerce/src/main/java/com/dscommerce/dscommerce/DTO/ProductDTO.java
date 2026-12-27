package com.dscommerce.dscommerce.DTO;


import com.dscommerce.dscommerce.Entities.Product;
import jakarta.validation.constraints.*;
/*
SEMPRE VAMOS VALIDAR E VERIFICAR SE OS DADOS ESTÃO CORRETOS NO DTO
 */

public class ProductDTO {

    private Long id;

    @Size(min = 3, max = 80, message = "Nome entre 3 a 80 caracteres")
    @NotBlank(message = "Preencha o campo")
    private String name;

    @Size(min = 10, message = "Descrição deve ter no minimo 10 caracteres")
    @NotBlank
    private String description;

    @Positive(message = "Preço do produto deve ser positivo")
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
