package com.micro.ecom_order_service.client.config;

import feign.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


//so in this class we override the beans provided by feign and customze it feat

@Configuration
public class FeignConfig {

    @Bean
    public Logger.Level feignLoggerLevel()
    {
        return Logger.Level.FULL;
    }
}

//logging.level.com.micro.ecom_order_service.client=DEBUG  we have to add thid in app.proper
//Spring Boot does not print DEBUG-level logs by default.
//without it springboot only prints ERROR , WARN , INFO  not print DEBUG , TRACE

//but this class provide config for all then client like inventary clien then orderclient and
//other s also

//when we wants to custom config foe specific client or each client then we have to make
// another class for that client and customize feat there or override all beans in that class

//name as InventaryFeignClientConfig  and in that client we need to add another parameter
// as   configuration=InventaryFeignClientConfig .class)
//this is now we do perclient config