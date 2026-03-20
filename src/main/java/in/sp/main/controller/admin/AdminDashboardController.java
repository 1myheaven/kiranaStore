package in.sp.main.controller.admin;

import in.sp.main.entity.Order;
import in.sp.main.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Admin dashboard – shows overview statistics.
 */
@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final ProductService productService;
    private final OrderService orderService;
    private final GalleryService galleryService;
    private final OfferService offerService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalProducts", productService.countActiveProducts());
        model.addAttribute("totalOrders", orderService.getAllOrders().size());
        model.addAttribute("pendingOrders", orderService.countByStatus(Order.OrderStatus.PENDING));
        model.addAttribute("completedOrders", orderService.countByStatus(Order.OrderStatus.COMPLETED));
        model.addAttribute("totalGallery", galleryService.countActiveImages());
        model.addAttribute("totalOffers", offerService.getActiveOffers().size());
        model.addAttribute("recentOrders", orderService.getAllOrders().stream().limit(5).toList());
        return "admin/dashboard";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "admin/login";
    }
}
