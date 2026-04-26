package spring_boot.session15_it210_baitonghop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import spring_boot.session15_it210_baitonghop.model.Product;
import spring_boot.session15_it210_baitonghop.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Page<Product> getFilteredProducts(String search, Double minPrice, Double maxPrice, int page) {
        if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
            throw new RuntimeException("Lỗi: Giá bắt đầu không được lớn hơn giá kết thúc!");
        }
        int validatedPage = Math.max(page, 0);
        Pageable pageable = PageRequest.of(validatedPage, 10, Sort.by("price").descending());

        Specification<Product> spec = (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (search != null && !search.isEmpty()) {
                predicate = cb.and(predicate, cb.like(root.get("productName"), "%" + search + "%"));
            }

            if (minPrice != null) {
                predicate = cb.and(predicate, cb.ge(root.get("price"), minPrice));
            }

            if (maxPrice != null) {
                predicate = cb.and(predicate, cb.le(root.get("price"), maxPrice));
            }

            return predicate;
        };

        return productRepository.findAll(spec, pageable);
    }
}