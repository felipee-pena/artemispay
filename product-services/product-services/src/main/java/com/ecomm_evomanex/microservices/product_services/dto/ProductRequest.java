package com.ecomm_evomanex.microservices.product_services.dto;
import java.math.BigDecimal;
public record ProductRequest(String id, String name, String description, BigDecimal price) {
}
