package in.sp.main.controller.publicsite;

import in.sp.main.service.OfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/offers")
@RequiredArgsConstructor
public class OffersPublicController {

    private final OfferService offerService;

    @GetMapping
    public String offers(Model model) {
        model.addAttribute("offers", offerService.getActiveOffers());
        return "public/offers";
    }
}
