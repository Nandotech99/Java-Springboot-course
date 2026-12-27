package com.dscommerce.dscommerce.Services;

import com.dscommerce.dscommerce.DTO.ProductDTO;
import com.dscommerce.dscommerce.Entities.Product;
import com.dscommerce.dscommerce.Repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired // INJEÇÃO DE DEPENDENCIA
    private ProductRepository productRepository;

    @Transactional(readOnly = true)
    public ProductDTO findById(Long id){
        Optional<Product> result = productRepository.findById(id);
        Product product = result.get();

        ProductDTO dto =new ProductDTO(product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getImgUrl());
        return dto;
    }

    @Transactional(readOnly = true)
    public Page<ProductDTO> findAll(Pageable pageable){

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
    public ProductDTO uptade  (Long id,ProductDTO dto){

        Product product=productRepository.getReferenceById(id); // ESSE METODO ENCONTRA O OBJETO NO JAVA,NÃO NO BANDO DADOS

   converterParaEntidade(product,dto);
        productRepository.save(product);

        return new ProductDTO(product);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    // CONVERTE DTO PARA PRODUTO
    private void converterParaEntidade(Product product, ProductDTO dto) {
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setImgUrl(dto.getImgUrl());
        product.setPrice(dto.getPrice());
    }


}
