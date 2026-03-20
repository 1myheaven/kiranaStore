package in.sp.main.controller.admin;

import in.sp.main.dto.OfferDTO;
import in.sp.main.entity.Offer;
import in.sp.main.service.OfferService;
import in.sp.main.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Admin controller for managing product offers/discounts.
 */
@Controller
@RequestMapping("/admin/offers")
@RequiredArgsConstructor
public class AdminOfferController {

    private final OfferService offerService;
    private final ProductService productService;

    @GetMapping
    public String listOffers(Model model) {
        model.addAttribute("offers", offerService.getAllOffers());
        return "admin/offers/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("offerDTO", new OfferDTO());
        model.addAttribute("products", productService.getActiveProducts());
        return "admin/offers/form";
    }

    @PostMapping("/save")
    public String saveOffer(
            @Valid @ModelAttribute("offerDTO") OfferDTO offerDTO,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("products", productService.getActiveProducts());
            return "admin/offers/form";
        }

        offerService.saveOffer(offerDTO);
        redirectAttributes.addFlashAttribute("successMessage", "Offer created successfully!");
        return "redirect:/admin/offers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Offer offer = offerService.getOfferById(id);

        OfferDTO dto = new OfferDTO();
        dto.setId(offer.getId());
        dto.setProductId(offer.getProduct() != null ? offer.getProduct().getId() : null);
        dto.setDiscountPercentage(offer.getDiscountPercentage());
        dto.setValidFrom(offer.getValidFrom());
        dto.setValidUntil(offer.getValidUntil());
        dto.setDescription(offer.getDescription());
        dto.setActive(offer.isActive());

        model.addAttribute("offerDTO", dto);
        model.addAttribute("products", productService.getActiveProducts());
        return "admin/offers/form";
    }

    @PostMapping("/update/{id}")
    public String updateOffer(
            @PathVariable Long id,
            @Valid @ModelAttribute("offerDTO") OfferDTO offerDTO,
            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("products", productService.getActiveProducts());
            return "admin/offers/form";
        }

        offerService.updateOffer(id, offerDTO);
        redirectAttributes.addFlashAttribute("successMessage", "Offer updated successfully!");
        return "redirect:/admin/offers";
    }

    @GetMapping("/delete/{id}")
    public String deleteOffer(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        offerService.deleteOffer(id);
        redirectAttributes.addFlashAttribute("successMessage", "Offer deleted successfully!");
        return "redirect:/admin/offers";
    }
}
