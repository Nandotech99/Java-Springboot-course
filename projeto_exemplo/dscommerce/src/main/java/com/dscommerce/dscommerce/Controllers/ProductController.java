package com.dscommerce.dscommerce.Controllers;

import com.dscommerce.dscommerce.DTO.ProductDTO;
import com.dscommerce.dscommerce.Services.Exceptions.DatabaseException;
import com.dscommerce.dscommerce.Services.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/products")// ROTA PARA ACESSAR O CONTROLLER
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductDTO findById(@PathVariable Long id){ // PARA REBECER A VARIAVEL PELA ROTA

        return service.findById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ProductDTO> findAll(Pageable pageable){
        return service.findAll(pageable);
    }

    @PostMapping
    public ResponseEntity <ProductDTO> insert(@Valid @RequestBody ProductDTO dto){ // REQUEST BODY USANDO PARA RECEBER  O CORPO DO JSON
        dto= service.insert(dto);

        // PARA  RETORNAR COM O LINK DO RECURSO CRIADO NO HEADER
        URI uri= ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(dto.getId()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ProductDTO uptade(@PathVariable Long id, @Valid @RequestBody ProductDTO dto){

    return service.uptade(id ,dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) throws DatabaseException {
        service.delete(id);
    }
}
