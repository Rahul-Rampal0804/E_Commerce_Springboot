package org.example.ecommercespring.gateway;

import org.example.ecommercespring.dto.ProductDTO;
import org.example.ecommercespring.dto.RatingDTO;
import org.example.ecommercespring.gateway.api.FakeStoreProductApi;
import org.example.ecommercespring.gateway.model.FakeStoreProduct;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class FakeStoreProductGateway {

    private final FakeStoreProductApi productApi;

    public FakeStoreProductGateway(FakeStoreProductApi productApi) {
        this.productApi = productApi;
    }

    public List<ProductDTO> getAllProducts() throws IOException {
        List<FakeStoreProduct> products = productApi.getAllProducts().execute().body();
        if (products == null) {
            throw new IOException("Failed to fetch products from FakeStore API");
        }
        return products.stream().map(this::mapToDto).toList();
    }

    public ProductDTO getProductById(Long id) throws IOException {
        FakeStoreProduct product = productApi.getProductById(id).execute().body();
        if (product == null) {
            throw new IOException("Failed to fetch product from FakeStore API");
        }
        return mapToDto(product);
    }

    private ProductDTO mapToDto(FakeStoreProduct p) {
        RatingDTO rating = p.getRating() == null ? null : RatingDTO.builder()
                .rate(p.getRating().getRate())
                .count(p.getRating().getCount())
                .build();
        return ProductDTO.builder()
                .id(p.getId())
                .title(p.getTitle())
                .price(p.getPrice())
                .description(p.getDescription())
                .category(p.getCategory())
                .image(p.getImage())
                .rating(rating)
                .build();
    }
}


