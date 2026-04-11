package com.projectai.aithaykhue.controller;

import com.projectai.aithaykhue.response.BaseResponse;
import com.projectai.aithaykhue.services.imp.CategoriesServicesImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoriesController {

    @Autowired
    private CategoriesServicesImp  categoriesServicesImp;

    @GetMapping()
    public ResponseEntity<?> getAllCategories(){
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.setCode(HttpStatus.OK.value());
        baseResponse.setMessage("Lay categories thanh cong");
        baseResponse.setData(categoriesServicesImp.getAllCategories());

        return ResponseEntity.ok(baseResponse);
    }
}
