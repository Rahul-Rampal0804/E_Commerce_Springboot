package org.example.ecommercespring.services;

import org.example.ecommercespring.dto.ProductDTO;

import java.io.IOException;
import java.util.List;

public interface IProductService {
    List<ProductDTO> getAllProducts() throws IOException;
    ProductDTO getProductById(Long id) throws IOException;
}


