package com.example.desafio_cap_03.Repository;


import com.example.desafio_cap_03.Entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client,Long>{

}