package com.cdtn.product.controller;

import com.cdtn.product.dto.base.respone.BaseResponseData;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CategoryController {

    @GetMapping("")
    public ResponseEntity<BaseResponseData> getAllUser() {
        try {
            return ResponseEntity.ok(new BaseResponseData(200, "OKE", null));
        } catch (Exception e) {
            return ResponseEntity.ok(new BaseResponseData(500, "Error", e.getMessage()));
        }
    }
}





