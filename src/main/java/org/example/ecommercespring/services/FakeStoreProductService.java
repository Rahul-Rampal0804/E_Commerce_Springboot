package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.ProductDTO;
import org.example.ecommercespring.gateway.FakeStoreProductGateway;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class FakeStoreProductService implements IProductService {

    private final FakeStoreProductGateway productGateway;

    public FakeStoreProductService(FakeStoreProductGateway productGateway) {
        this.productGateway = productGateway;
    }

    @Override
    public List<ProductDTO> getAllProducts() throws IOException {
        return productGateway.getAllProducts();
    }

    @Override
    public ProductDTO getProductById(Long id) throws IOException {
        return productGateway.getProductById(id);
    }
}


