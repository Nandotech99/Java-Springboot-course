package com.dscommerce.dscommerce.Repositories;

import com.dscommerce.dscommerce.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {
//

    
}
