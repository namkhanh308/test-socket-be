package com.cdtn.product.controller;

import com.cdtn.product.dto.base.respone.BaseResponseData;
import com.cdtn.product.enums.ProductEnums;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/common")
@RequiredArgsConstructor
public class CommonController {
    @GetMapping("/demand")
    public ResponseEntity<BaseResponseData> getLoaiHoSo() {
        try {
            return ResponseEntity.ok(new BaseResponseData(200, "OKE", ProductEnums.DemandEnums.getList()));
        } catch (Exception e) {
            return ResponseEntity.ok(new BaseResponseData(500, "Error", e.getMessage()));
        }
    }
}
