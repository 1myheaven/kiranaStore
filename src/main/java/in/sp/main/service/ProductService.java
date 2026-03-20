package in.sp.main.service;

import in.sp.main.dto.ProductDTO;
import in.sp.main.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    List<Product> getActiveProducts();
    List<Product> getFeaturedProducts();
    List<Product> searchProducts(String name, Long categoryId);
    Product getProductById(Long id);
    Product saveProduct(ProductDTO dto);
    Product updateProduct(Long id, ProductDTO dto);
    void deleteProduct(Long id);
    long countActiveProducts();
}
