package in.sp.main.controller.admin;

import in.sp.main.service.GalleryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Admin controller for managing gallery images.
 */
@Controller
@RequestMapping("/admin/gallery")
@RequiredArgsConstructor
public class AdminGalleryController {

    private final GalleryService galleryService;

    @GetMapping
    public String listGallery(Model model) {
        model.addAttribute("images", galleryService.getAllGalleryImages());
        return "admin/gallery/list";
    }

    @PostMapping("/upload")
    public String uploadImage(
            @RequestParam("imageFile") MultipartFile imageFile,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "description", required = false) String description,
            RedirectAttributes redirectAttributes) {

        if (imageFile.isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Please select an image to upload.");
            return "redirect:/admin/gallery";
        }

        try {
            galleryService.uploadImage(imageFile, title, description);
            redirectAttributes.addFlashAttribute("successMessage", "Image uploaded successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Upload failed: " + e.getMessage());
        }
        return "redirect:/admin/gallery";
    }

    @GetMapping("/delete/{id}")
    public String deleteImage(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        galleryService.deleteImage(id);
        redirectAttributes.addFlashAttribute("successMessage", "Image deleted successfully!");
        return "redirect:/admin/gallery";
    }
}
