package in.sp.main.service.impl;

import in.sp.main.dto.OfferDTO;
import in.sp.main.entity.Offer;
import in.sp.main.entity.Product;
import in.sp.main.repository.OfferRepository;
import in.sp.main.repository.ProductRepository;
import in.sp.main.service.OfferService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OfferServiceImpl implements OfferService {

    private final OfferRepository offerRepository;
    private final ProductRepository productRepository;

    @Override
    public List<Offer> getAllOffers() {
        return offerRepository.findAll();
    }

    @Override
    public List<Offer> getActiveOffers() {
        return offerRepository.findAllCurrentlyActive(LocalDate.now());
    }

    @Override
    public Offer getOfferById(Long id) {
        return offerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Offer not found with id: " + id));
    }

    @Override
    @Transactional
    public Offer saveOffer(OfferDTO dto) {
        Offer offer = new Offer();
        mapDtoToOffer(dto, offer);
        return offerRepository.save(offer);
    }

    @Override
    @Transactional
    public Offer updateOffer(Long id, OfferDTO dto) {
        Offer offer = getOfferById(id);
        mapDtoToOffer(dto, offer);
        return offerRepository.save(offer);
    }

    @Override
    @Transactional
    public void deleteOffer(Long id) {
        offerRepository.deleteById(id);
    }

    private void mapDtoToOffer(OfferDTO dto, Offer offer) {
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + dto.getProductId()));
        offer.setProduct(product);
        offer.setDiscountPercentage(dto.getDiscountPercentage());
        offer.setValidFrom(dto.getValidFrom());
        offer.setValidUntil(dto.getValidUntil());
        offer.setDescription(dto.getDescription());
        offer.setActive(dto.isActive());
    }
}
