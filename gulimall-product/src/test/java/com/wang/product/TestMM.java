package com.wang.product;

import com.wang.product.entity.BrandEntity;
import com.wang.product.service.BrandService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
public class TestMM {


    @Resource
    private BrandService brandService;

    @Test
    public void TestMybatis() {
        BrandEntity brandEntity = new BrandEntity();
        brandEntity.setName("华为");
        brandService.save(brandEntity);

    }
}
