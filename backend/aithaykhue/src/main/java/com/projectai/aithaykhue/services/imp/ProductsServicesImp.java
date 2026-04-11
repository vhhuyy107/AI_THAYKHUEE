package com.projectai.aithaykhue.services.imp;

import com.projectai.aithaykhue.dto.ProductDTO;
import com.projectai.aithaykhue.entity.Categories;
import com.projectai.aithaykhue.entity.Products;
import com.projectai.aithaykhue.mapper.ProductMapper;
import com.projectai.aithaykhue.repository.CategoriesRepository;
import com.projectai.aithaykhue.repository.ProductRepository;
import com.projectai.aithaykhue.request.GetProductsRequest;
import com.projectai.aithaykhue.services.ProductsServices;
import org.hibernate.query.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductsServicesImp implements ProductsServices {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoriesRepository categoriesRepository;

    @Override
    public List<ProductDTO> getProducts() {
        List<Products> list = productRepository.findByIsActiveTrue();
        List<ProductDTO> listDTO = new ArrayList<>();
        for (Products product : list) {
            ProductDTO productDTO = new ProductDTO();
            productDTO.setId(product.getId());
            productDTO.setName(product.getName());
            productDTO.setDescription(product.getDescription());
            if (product.getCategory() != null) {
                productDTO.setCategoryName(product.getCategory().getName());
            }
            listDTO.add(productDTO);
        }
        return listDTO;
    }

    @Override
    public ProductDTO getProductById(int id) {
        Optional<Products> optionalProducts = productRepository.findById(id);
        if(optionalProducts.isPresent())
        {
            Products products = optionalProducts.get();
            if (products.isActive()) {
                ProductDTO productDTO = ProductMapper.toProductDTO(products);
                return productDTO;
            }
        }
        return null;
    }

    @Override
    public List<ProductDTO> getAllProductsPaging(int pageNumber, int pageSize) {
        Pageable pageRequest = PageRequest.of(pageNumber, pageSize);

        return productRepository.findByIsActiveTrue()
                .stream()
                .map(ProductMapper::toProductDTO)
                .toList();
    }

    @Override
    public ProductDTO insertProduct(ProductDTO productDTO) {
        Products products = new Products();
        products.setName(productDTO.getName());
        products.setDescription(productDTO.getDescription());
        products.setBasePrice(productDTO.getBasePrice());
        products.setActive(true);

        if (productDTO.getCategoryId() != null) {
            Optional<Categories> optionalCategory = categoriesRepository.findById(productDTO.getCategoryId());
            if (optionalCategory.isPresent()) {
                products.setCategory(optionalCategory.get());
            } else {
                return null;
            }
        }

        Products savedProduct = productRepository.save(products);
        return ProductMapper.toProductDTO(savedProduct);
    }

    @Override
    public List<ProductDTO> getProductByKeywordAndCategoryPaging(GetProductsRequest getProductsRequest) {
        List<Products> productsList = productRepository.findByIsActiveTrue();

        List<ProductDTO> productDTOList = productsList.stream()
                .filter(product -> {
                    if (getProductsRequest.getKeyword() == null || getProductsRequest.getKeyword().trim().isEmpty()) {
                        return true;
                    }
                    return product.getName() != null &&
                            product.getName().toLowerCase()
                                    .contains(getProductsRequest.getKeyword().trim().toLowerCase());
                })
                .filter(product -> {
                    if (getProductsRequest.getCategory() == null || getProductsRequest.getCategory().trim().isEmpty()) {
                        return true;
                    }
                    return product.getCategory() != null &&
                            product.getCategory().getName() != null &&
                            product.getCategory().getName().toLowerCase()
                                    .contains(getProductsRequest.getCategory().trim().toLowerCase());
                })
                .sorted((p1, p2) -> {
                    BigDecimal price1 = p1.getBasePrice() != null ? p1.getBasePrice() : BigDecimal.ZERO;
                    BigDecimal price2 = p2.getBasePrice() != null ? p2.getBasePrice() : BigDecimal.ZERO;

                    if ("price".equalsIgnoreCase(getProductsRequest.getSort())
                            || "basePrice".equalsIgnoreCase(getProductsRequest.getSort())) {
                        return price1.compareTo(price2);
                    }

                    return Integer.compare(p1.getId(), p2.getId());
                })
                .map(ProductMapper::toProductDTO)
                .toList();

        int fromIndex = (getProductsRequest.getPageNumber() - 1) * getProductsRequest.getPageSize();
        int toIndex = Math.min(fromIndex + getProductsRequest.getPageSize(), productDTOList.size());

        if (fromIndex >= productDTOList.size()) {
            return List.of();
        }

        return productDTOList.subList(fromIndex, toIndex);
    }
}
