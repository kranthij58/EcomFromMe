package com.kranthi.ecommerceExample.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}
