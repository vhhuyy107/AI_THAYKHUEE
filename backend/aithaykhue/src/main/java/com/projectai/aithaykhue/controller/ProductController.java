package com.projectai.aithaykhue.controller;

import com.projectai.aithaykhue.dto.ProductDTO;
import com.projectai.aithaykhue.request.GetProductsRequest;
import com.projectai.aithaykhue.response.BaseResponse;
import com.projectai.aithaykhue.services.imp.ProductsServicesImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductsServicesImp productsServicesImp;

    @GetMapping
    public ResponseEntity<?> getAllProducts(GetProductsRequest getProductsRequest) {
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setMessage("Thanh cong lay danh sach phan trang");
        baseResponse.setData(productsServicesImp.getAllProductsPaging(getProductsRequest.getPageNumber(), getProductsRequest.getPageSize()));
        return ResponseEntity.ok(baseResponse);

    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable int id) {
        BaseResponse baseResponse = new BaseResponse();

        ProductDTO productDTO = productsServicesImp.getProductById(id);

        if(productDTO == null){
            baseResponse.setCode(HttpStatus.NOT_FOUND.value());
            baseResponse.setMessage("Khong tim thay san pham");
            baseResponse.setData(productDTO);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(baseResponse);
        }

        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setMessage("Tim thay san pham " + productDTO.getName() + " Thanh cong");
        baseResponse.setData(productDTO);

        return ResponseEntity.ok(baseResponse);
    }

    @GetMapping("/search")
    public ResponseEntity<?> getProductsByKeywordAndCategory(GetProductsRequest getProductsRequest) {
        BaseResponse baseResponse = new BaseResponse();

        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setMessage("Thanh cong lay san pham theo keyword va category va gia bao gom pageNumber va pageSize");
        baseResponse.setData(productsServicesImp.getProductByKeywordAndCategoryPaging(getProductsRequest));
        return ResponseEntity.ok(baseResponse);
    }

}
