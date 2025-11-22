package com.cdtn.product.enums;

import com.cdtn.product.dto.base.respone.SelectOptionResponse;
import com.cdtn.product.exception.StoreException;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductEnums {
    public  enum DemandEnums {
        GIAITRI(1, "GIẢI TRÍ"),
        HOCTAP(2, "Học tập");
        private final Integer code;
        private final String name;
        DemandEnums(Integer code, String name) {
            this.code = code;
            this.name = name;
        }

        public Integer getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

        public static String checkName(Integer code){
            if (Objects.nonNull(code)) {
                return Stream.of(DemandEnums.values())
                        .filter(deman -> deman.getCode().equals(code))
                        .map(DemandEnums::getName)
                        .findFirst()
                        .orElseThrow(() -> new StoreException("DemandEnums not found with code " + code));
            }
            throw new StoreException("DemandEnums status is null");
        }
        public static List<SelectOptionResponse> getList() {
            return Stream.of(DemandEnums.values())
                    .map(e -> new SelectOptionResponse(e.getCode(), e.getName()))
                    .collect(Collectors.toList());
        }
    }
}
