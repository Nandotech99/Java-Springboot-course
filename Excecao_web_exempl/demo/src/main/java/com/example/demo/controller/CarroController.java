package com.example.demo.controller;

import com.example.demo.dto.CarroDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.demo.service.CarroService;
import org.springframework.data.domain.*;


@RestController
@RequestMapping (value = "/carros")
public class CarroController {
    @Autowired
    private CarroService service;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.FOUND)
    public CarroDto findById(@PathVariable Long id){
        return service.findById(id);
    }
    @GetMapping
    @ResponseStatus(HttpStatus.FOUND)
    public  Page<CarroDto> findAll(Pageable pageable){
        return service.findAll(pageable);
    }
    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public CarroDto insert(@Valid @RequestBody CarroDto dto){
        return service.insert(dto);
    }
    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CarroDto uptade(@PathVariable Long id,@Valid @RequestBody CarroDto dto ){
        return service.uptade(id,dto);
    }
    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}
