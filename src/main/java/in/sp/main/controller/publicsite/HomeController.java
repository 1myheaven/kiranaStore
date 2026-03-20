package in.sp.main.controller.publicsite;

import in.sp.main.service.GalleryService;
import in.sp.main.service.OfferService;
import in.sp.main.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for the public-facing Home, About pages.
 */
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final OfferService offerService;
    private final GalleryService galleryService;

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("featuredProducts", productService.getFeaturedProducts());
        model.addAttribute("activeOffers", offerService.getActiveOffers());
        model.addAttribute("galleryImages", galleryService.getActiveGalleryImages());
        return "public/home";
    }

    @GetMapping("/about")
    public String about() {
        return "public/about";
    }

    @GetMapping("/403")
    public String accessDenied() {
        return "public/403";
    }
}
