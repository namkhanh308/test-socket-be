package com.cdtn.product.dto.base.respone;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SelectOptionResponse {
    private Integer value;
    private String name;
}
