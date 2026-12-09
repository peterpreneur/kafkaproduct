package com.peterpreneur.kafkademo.rest;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

/**
 * CreateProductRestModel
 */
@Getter
@Setter
public class CreateProductRestModel {

    private String title;
    private BigDecimal price;
    private Integer quantity;
}
