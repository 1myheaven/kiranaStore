package in.sp.main.service.impl;

import in.sp.main.entity.Gallery;
import in.sp.main.repository.GalleryRepository;
import in.sp.main.service.FileUploadService;
import in.sp.main.service.GalleryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GalleryServiceImpl implements GalleryService {

    private final GalleryRepository galleryRepository;
    private final FileUploadService fileUploadService;

    @Override
    public List<Gallery> getActiveGalleryImages() {
        return galleryRepository.findByActiveTrueOrderByUploadedAtDesc();
    }

    @Override
    public List<Gallery> getAllGalleryImages() {
        return galleryRepository.findAll();
    }

    @Override
    @Transactional
    public Gallery uploadImage(MultipartFile file, String title, String description) {
        String imagePath = fileUploadService.saveFile(file, "gallery");

        Gallery gallery = new Gallery();
        gallery.setImagePath(imagePath);
        gallery.setTitle(title);
        gallery.setDescription(description);
        gallery.setActive(true);

        return galleryRepository.save(gallery);
    }

    @Override
    @Transactional
    public void deleteImage(Long id) {
        Gallery gallery = galleryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gallery image not found with id: " + id));
        fileUploadService.deleteFile(gallery.getImagePath());
        galleryRepository.delete(gallery);
    }

    @Override
    public long countActiveImages() {
        return galleryRepository.countByActiveTrue();
    }
}
