package in.sp.main.repository;

import in.sp.main.entity.Gallery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    List<Gallery> findByActiveTrueOrderByUploadedAtDesc();
    long countByActiveTrue();
}
