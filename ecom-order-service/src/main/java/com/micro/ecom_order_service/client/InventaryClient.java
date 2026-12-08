package com.micro.ecom_order_service.client;

import com.micro.ecom_order_service.client.config.InventaryFeignClientConfig;
import com.micro.ecom_order_service.model.Inventary;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "inventary-service", url = "http://localhost:8080"
           ,configuration=InventaryFeignClientConfig.class)
public interface InventaryClient {

    @GetMapping("/inventary/{productid}")
        //path from inventaryser which return inventary
    Inventary getInventary(@PathVariable Long productid);

    @PostMapping("/inventary")
    String updateInventary(@RequestBody Inventary inventary);
}