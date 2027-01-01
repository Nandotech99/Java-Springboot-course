package com.example.demo.repository;

import org.springframework.stereotype.Repository;
import com.example.demo.entitie.Carro;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CarroRepository extends JpaRepository<Carro,Long>{
}
