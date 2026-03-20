package in.sp.main.repository;

import in.sp.main.entity.Offer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface OfferRepository extends JpaRepository<Offer, Long> {

    @Query("SELECT o FROM Offer o WHERE o.active = true AND o.validFrom <= :today AND o.validUntil >= :today")
    List<Offer> findAllCurrentlyActive(LocalDate today);

    Optional<Offer> findByProductId(Long productId);

    boolean existsByProductId(Long productId);
}
