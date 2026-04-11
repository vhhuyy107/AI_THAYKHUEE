package com.projectai.aithaykhue.services;

import com.projectai.aithaykhue.dto.ProductDTO;
import com.projectai.aithaykhue.request.GetProductsRequest;
import com.projectai.aithaykhue.response.ProductResponse;
import org.hibernate.query.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductsServices {
    public List<ProductDTO> getProducts();

    public ProductDTO getProductById(int id);

    public List<ProductDTO> getAllProductsPaging(int pageNumber, int pageSize);

    public ProductDTO insertProduct(ProductDTO productDTO);

    public List<ProductDTO> getProductByKeywordAndCategoryPaging(GetProductsRequest  getProductsRequest);

}
