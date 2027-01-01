package com.example.demo.dto;
import java.time.LocalDate;

import com.example.demo.entitie.Carro;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Service;

public class CarroDto {
    private Long id;

    @NotBlank(message = "O modelo deve ter no minimo 3 caracteres")
    @Size(min = 3,max = 100)
    private String modelo;

    @NotBlank(message = "A placa deve ter no minimo 3 caracteres")
    @Size(min = 3,max = 6)
    private String placa;

    @Positive(message = "Preço precisa ser maior ou igual a 0")
    private Double preco;

    @PastOrPresent(message = "Data de fabricação deve estar entre o passado e o presente")
    private LocalDate dataFabricacao;

    public CarroDto() {
    }

    public CarroDto(Long id, String modelo, String placa, Double preco,LocalDate dataFabricacao) {
        this.id = id;
        this.modelo = modelo;
        this.placa = placa;
        this.preco = preco;
        this.dataFabricacao=dataFabricacao;

    }
    public CarroDto(Carro carro) {
        setPreco(carro.getPreco());
        setPlaca(carro.getPlaca());
        setModelo(carro.getModelo());
        setDataFabricacao(carro.getDataFabricacao());
    }

    public LocalDate getDataFabricacao() {
        return dataFabricacao;
    }

    public void setDataFabricacao(LocalDate dataFabricacao) {
        this.dataFabricacao = dataFabricacao;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
}
