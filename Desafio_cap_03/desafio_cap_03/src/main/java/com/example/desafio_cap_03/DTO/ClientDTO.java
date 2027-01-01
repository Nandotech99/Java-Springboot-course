package com.example.desafio_cap_03.DTO;

import com.example.desafio_cap_03.Entities.Client;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
public class ClientDTO {

    private Long id;
    @NotBlank(message = "Preencha o campo")
    @Size(min = 3,max = 100)
    private String name;

    @NotBlank(message = "Preencha o campo")
    private String cpf;

    @Positive(message = "Renda deve ser positiva")
    private Double income;

    @PastOrPresent(message = "insira uma data valida")
    private LocalDate birthDate;

    @Positive(message = "Insira  um numero positivo")
    @Min(value = 0)
    private Integer children;

    public ClientDTO(Long id, String name, String cpf, Double income, LocalDate birthDate, Integer children) {
        this.id = id;
        this.name = name;
        this.cpf = cpf;
        this.income = income;
        this.birthDate = birthDate;
        this.children = children;
    }


    public ClientDTO(Client client) {
        this.id = client.getId();
        this.name = client.getName();
        this.cpf = client.getCpf();
        this.income = client.getIncome();
        this.birthDate = client.getBirthDate();
        this.children = client.getChildren();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public Double getIncome() {
        return income;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public Integer getChildren() {
        return children;
    }
}
