package com.backend.wavelength.services;

import com.backend.wavelength.models.Product;

import java.util.List;


public interface ProductService {

    Product FindOneProduct (Long productId);
    Product FindOneProductOfClient (Long productId, Long clientId);
    List<Product> FindAllProducts();
    List<Product> FindProductsOfClient (Long clientId);
}
