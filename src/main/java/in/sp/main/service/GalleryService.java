package in.sp.main.service;

import in.sp.main.entity.Gallery;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface GalleryService {
    List<Gallery> getActiveGalleryImages();
    List<Gallery> getAllGalleryImages();
    Gallery uploadImage(MultipartFile file, String title, String description);
    void deleteImage(Long id);
    long countActiveImages();
}
