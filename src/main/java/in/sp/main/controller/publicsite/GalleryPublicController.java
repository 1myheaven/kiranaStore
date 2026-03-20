package in.sp.main.controller.publicsite;

import in.sp.main.service.GalleryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gallery")
@RequiredArgsConstructor
public class GalleryPublicController {

    private final GalleryService galleryService;

    @GetMapping
    public String gallery(Model model) {
        model.addAttribute("images", galleryService.getActiveGalleryImages());
        return "public/gallery";
    }
}
