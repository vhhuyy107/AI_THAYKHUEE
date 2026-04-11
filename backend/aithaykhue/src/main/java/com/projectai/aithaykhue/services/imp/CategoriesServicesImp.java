package com.projectai.aithaykhue.services.imp;

import com.projectai.aithaykhue.dto.CategoriesDTO;
import com.projectai.aithaykhue.entity.Categories;
import com.projectai.aithaykhue.mapper.CategoriesMapper;
import com.projectai.aithaykhue.repository.CategoriesRepository;
import com.projectai.aithaykhue.services.CategoriesServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriesServicesImp implements CategoriesServices {

    @Autowired
    private CategoriesRepository categoriesRepository;


    @Override
    public List<CategoriesDTO> getAllCategories() {
        List<Categories>  categories = categoriesRepository.findAll();

        List<CategoriesDTO> categoriesDTOList = new ArrayList<>();



        return categoriesRepository.findAll()
                .stream()
                .map(CategoriesMapper::toCategoriesDTO)
                .toList();
    }
}
