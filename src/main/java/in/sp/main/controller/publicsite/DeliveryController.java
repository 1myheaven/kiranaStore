package in.sp.main.controller.publicsite;

import in.sp.main.dto.OrderDTO;
import in.sp.main.entity.Order;
import in.sp.main.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller for the public Home Delivery order form.
 */
@Controller
@RequestMapping("/delivery")
@RequiredArgsConstructor
public class DeliveryController {

    private final OrderService orderService;

    @GetMapping
    public String deliveryForm(Model model) {
        model.addAttribute("orderDTO", new OrderDTO());
        return "public/delivery";
    }

    @PostMapping("/submit")
    public String submitOrder(
            @Valid @ModelAttribute("orderDTO") OrderDTO orderDTO,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "public/delivery";
        }

        try {
            Order order = orderService.placeOrder(orderDTO);
            redirectAttributes.addFlashAttribute("orderId", order.getId());
            redirectAttributes.addFlashAttribute("customerName", order.getCustomerName());
            return "redirect:/delivery/confirmation";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Something went wrong. Please try again.");
            return "public/delivery";
        }
    }

    @GetMapping("/confirmation")
    public String confirmation() {
        return "public/delivery-confirmation";
    }
}
