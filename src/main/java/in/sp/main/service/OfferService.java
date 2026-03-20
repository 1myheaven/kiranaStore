package in.sp.main.service;

import in.sp.main.dto.OfferDTO;
import in.sp.main.entity.Offer;
import java.util.List;

public interface OfferService {
    List<Offer> getAllOffers();
    List<Offer> getActiveOffers();
    Offer getOfferById(Long id);
    Offer saveOffer(OfferDTO dto);
    Offer updateOffer(Long id, OfferDTO dto);
    void deleteOffer(Long id);
}
