package com.nando.Desafio_Componentes_Injecao_Dependencia.Entity;

public class Order {
    private Integer code;
    private Double basic;
    private Double discount;

    public Order(Integer codigo, Double valorBasico, Double discount) {
        this.code = codigo;
        this.basic = valorBasico;
        this.discount = discount;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public Double getBasic() {
        return basic;
    }

    public void setBasic(Double basic) {
        this.basic = basic;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }





}
