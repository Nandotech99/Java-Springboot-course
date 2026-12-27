package com.dscommerce.dscommerce.Services;

import com.dscommerce.dscommerce.DTO.ProductDTO;
import com.dscommerce.dscommerce.Entities.Product;
import com.dscommerce.dscommerce.Repositories.ProductRepository;
import com.dscommerce.dscommerce.Services.Exceptions.DatabaseException;
import com.dscommerce.dscommerce.Services.Exceptions.NotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {

    @Autowired // INJEÇÃO DE DEPENDENCIA
    private ProductRepository productRepository;

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id){

        Product product= productRepository.findById(id).orElseThrow(
           ()-> new NotFoundException("Produto não encontrado"));

        ProductDTO dto =new ProductDTO(product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getImgUrl());
        return dto;
    }

    @Transactional(readOnly = true)
    public Page<ProductDTO> findAll(Pageable pageable){ // PAGE E PAGEABLE É PARA CRIAR UA COLEÇÃO EM PAGINA DA WEB

        Page<Product> result=productRepository.findAll(pageable);

        // PARA CONVERTER A LISTA PRODUCT PARA ProductDTO
        return result.map(x->new ProductDTO(x));

        /* PRECISA CRIAR UM CONSTRUTOR NA CLASSE ProductDTO QUE
         RECEBE UM OBEJTO PRODUTO E O CONVERTE PARA ProductDTO
         */
    }

    @Transactional
    public ProductDTO insert (ProductDTO dto){

        Product product=new Product();

        converterParaEntidade(product,dto);

        productRepository.save(product);

        return new ProductDTO(product);
    }

    @Transactional
    public ProductDTO uptade  (Long id,ProductDTO dto) {
        try {
            Product product = productRepository.getReferenceById(id); // ESSE METODO ENCONTRA O OBJETO NO JAVA,NÃO NO BANDO DADOS

            converterParaEntidade(product, dto);
            productRepository.save(product);

            return new ProductDTO(product);

        } catch (EntityNotFoundException e) {

            throw new NotFoundException("Produto não encontrdo");
        }
    }

    @Transactional(propagation = Propagation.SUPPORTS)
    public void delete(Long id) throws DatabaseException {
        if(!productRepository.existsById(id)){
            throw new NotFoundException("Produto não encontrado!");
        }

        try {
            productRepository.deleteById(id);
        }
        catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Falha de integridade referencial");
        }    }

    // CONVERTE DTO PARA PRODUTO
    private void converterParaEntidade(Product product, ProductDTO dto) {
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setImgUrl(dto.getImgUrl());
        product.setPrice(dto.getPrice());
    }


}
