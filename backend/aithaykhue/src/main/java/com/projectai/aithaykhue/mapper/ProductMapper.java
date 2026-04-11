package com.projectai.aithaykhue.mapper;

import com.projectai.aithaykhue.dto.ProductDTO;
import com.projectai.aithaykhue.entity.Products;

public class ProductMapper {

    public static ProductDTO toProductDTO(Products products)
    {
        if(products == null) return null;
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(products.getId());
        productDTO.setName(products.getName());
        productDTO.setDescription(products.getDescription());
        productDTO.setBasePrice(products.getBasePrice());
        if (products.getCategory() != null)
        {
            productDTO.setCategoryId(products.getCategory().getId());
            productDTO.setCategoryName(products.getCategory().getName());
        }
        return productDTO;
    }
}
