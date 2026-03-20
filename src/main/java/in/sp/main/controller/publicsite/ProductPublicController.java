package in.sp.main.controller.publicsite;

import in.sp.main.service.CategoryService;
import in.sp.main.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Public-facing product listing and search controller.
 */
@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductPublicController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping
    public String products(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoryId,
            Model model) {

        model.addAttribute("products", productService.searchProducts(search, categoryId));
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("search", search);
        model.addAttribute("selectedCategoryId", categoryId);
        return "public/products";
    }

    @GetMapping("/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        return "public/product-detail";
    }
}
