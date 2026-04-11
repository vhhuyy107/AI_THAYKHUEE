package com.projectai.aithaykhue.mapper;

import com.projectai.aithaykhue.dto.CategoriesDTO;
import com.projectai.aithaykhue.entity.Categories;

public class CategoriesMapper {

    public static CategoriesDTO toCategoriesDTO(Categories categories){
        if(categories == null) return null;

        CategoriesDTO categoriesDTO = new CategoriesDTO();
        categoriesDTO.setId(categories.getId());
        categoriesDTO.setName(categories.getName());


        return categoriesDTO;

    }
}
