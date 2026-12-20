package com.ecomm_evomanex.microservices.order_service.dto;
import java.math.BigDecimal;
/**
 * OrderRequest
 */
public record OrderRequestDTO(Long Id, String orderNumer, String skuCode, BigDecimal price, Integer quantity) {
    
}
