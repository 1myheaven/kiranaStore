package in.sp.main.service.impl;

import in.sp.main.dto.ProductDTO;
import in.sp.main.entity.Category;
import in.sp.main.entity.Product;
import in.sp.main.repository.CategoryRepository;
import in.sp.main.repository.ProductRepository;
import in.sp.main.service.FileUploadService;
import in.sp.main.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final FileUploadService fileUploadService;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    @Override
    public List<Product> getFeaturedProducts() {
        return productRepository.findByFeaturedTrueAndActiveTrue();
    }

    @Override
    public List<Product> searchProducts(String name, Long categoryId) {
        return productRepository.searchByNameAndCategory(
                (name != null && name.isBlank()) ? null : name,
                categoryId
        );
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    @Override
    @Transactional
    public Product saveProduct(ProductDTO dto) {
        Product product = new Product();
        mapDtoToProduct(dto, product);
        return productRepository.save(product);
    }

    @Override
    @Transactional
    public Product updateProduct(Long id, ProductDTO dto) {
        Product product = getProductById(id);

        // Delete old image if a new one is uploaded
        if (dto.getImageFile() != null && !dto.getImageFile().isEmpty()) {
            fileUploadService.deleteFile(product.getImagePath());
        }

        mapDtoToProduct(dto, product);
        return productRepository.save(product);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        fileUploadService.deleteFile(product.getImagePath());
        productRepository.delete(product);
    }

    @Override
    public long countActiveProducts() {
        return productRepository.countByActiveTrue();
    }

    // ---- helpers ----

    private void mapDtoToProduct(ProductDTO dto, Product product) {
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        product.setFeatured(dto.isFeatured());
        product.setActive(dto.isActive());

        // Resolve category
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + dto.getCategoryId()));
        product.setCategory(category);

        // Handle image upload
        if (dto.getImageFile() != null && !dto.getImageFile().isEmpty()) {
            String imagePath = fileUploadService.saveFile(dto.getImageFile(), "products");
            product.setImagePath(imagePath);
        } else if (dto.getExistingImagePath() != null) {
            product.setImagePath(dto.getExistingImagePath());
        }
    }
}
