package com.projectai.aithaykhue.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GetProductsRequest {
    private int pageSize;
    private int pageNumber;
    private String keyword;
    private String category;
    private String sort = "basePrice";
}
