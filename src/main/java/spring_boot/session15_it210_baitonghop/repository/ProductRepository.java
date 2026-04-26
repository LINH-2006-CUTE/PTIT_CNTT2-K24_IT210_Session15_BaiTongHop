package spring_boot.session15_it210_baitonghop.repository;


import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;
import spring_boot.session15_it210_baitonghop.model.Product;
import spring_boot.session15_it210_baitonghop.model.dto.ProductDTO;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    List<Product> findAllByCategoryAndStatusTrue(String category);
    @Query("SELECT p FROM Product p ORDER BY p.stockQuantity ASC")
    Page<Product> findBestSellers(Pageable pageable);
    List<ProductDTO> findAllProjectedBy();
}