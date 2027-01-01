package com.example.demo.service;

import com.example.demo.dto.CarroDto;
import com.example.demo.entitie.Carro;
import com.example.demo.repository.CarroRepository;
import com.example.demo.service.exception.DataIntegrity;
import com.example.demo.service.exception.NotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.dao.DataIntegrityViolationException;


@Service
public class CarroService {
    @Autowired
    public CarroRepository repository;

    @Transactional(readOnly = true)
    public CarroDto findById(Long id){
        Carro carro=repository.findById(id).orElseThrow(()-> new NotFound("Carro não registrado"));
        CarroDto dto = new CarroDto(carro.getId(),
                                    carro.getModelo(),
                                    carro.getPlaca(),
                                    carro.getPreco(),
                                    carro.getDataFabricacao());
        return dto;
    }
    @Transactional(readOnly = true)
    public Page<CarroDto> findAll(Pageable pageable){
        Page<Carro> result=repository.findAll(pageable);
        return result.map(x->new CarroDto(x.getId(),x.getModelo(),x.getPlaca(),x.getPreco(),x.getDataFabricacao()));

    }
    @Transactional
    public CarroDto insert (CarroDto dto){
        Carro carro=new Carro();
        carro.setId(dto.getId());
        carro.setModelo(dto.getModelo());
        carro.setPlaca(dto.getPlaca());
        carro.setPreco(dto.getPreco());
        carro.setDataFabricacao(dto.getDataFabricacao());

        repository.save(carro);
        return dto;
    }
    @Transactional
    public CarroDto uptade (Long id ,CarroDto dto){
        try{
        Carro carro = repository.getReferenceById(id);
     carro.setPreco(dto.getPreco());
     carro.setPlaca(dto.getPlaca());
     carro.setModelo(dto.getModelo());
     carro.setDataFabricacao(dto.getDataFabricacao());

     repository.save(carro);

     return new CarroDto(carro);

    } catch (RuntimeException e) {
            throw new NotFound("Carro não encontrado");
        }
    }
    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id){
        // VERIFICAR SE O ID EXISTE
       if(!repository.existsById(id)){
           throw new NotFound("Carro não encontrado");
       }
       try {

           repository.deleteById(id);
       } catch (DataIntegrityViolationException e) {
           throw new DataIntegrity("Erro na integridade referencial dos dados");
       }
    }
}
