package com.peterpreneur.kafkademo.service;

import com.peterpreneur.kafkademo.rest.CreateProductRestModel;

public interface ProductService {

    String createProduct(CreateProductRestModel productRestModel);

}
