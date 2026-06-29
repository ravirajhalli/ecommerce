package com.raviraj.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    @NotBlank(message = "Name is required")
    private String CustomerName;

    @NotBlank(message = "Customer email is required")
    private String CustomerEmail;

    @NotEmpty(message = "Order must be least 1 ")
    private List<OrderItemRequest> items;
}
