package com.micro.ecom_order_service.client.config;

import com.micro.ecom_order_service.exceptions.InventaryErrorDecoder;
import feign.Logger;
import feign.Request;
import feign.RequestInterceptor;
import feign.Retryer;
import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;

@Configuration
public class InventaryFeignClientConfig {

        @Bean
        public Logger.Level invFeignLoggerLevel()
        {
            return Logger.Level.FULL;
        }

    @Bean
    public Request.Options options() {
        return new Request.Options(3000,5000,true);
    }
     //Connect timeout: max time to reach the other service  (in millsec means 3 sec)
    //Read timeout: max time to wait for the response after connecting
    //Follow redirects: if the server says "I moved to another URL", Feign follows automatically

    // why we use timeout real world problem

    //Sale day. Order Service handles 200 requests at the same time,
    // and has a pool of 200 threads. Product Service becomes slow.
    //example:
    //Request 1  -> thread waits 60 sec for Product Service...
    //Request 2  -> thread waits 60 sec...
    //...
    //Request 200 -> thread waits 60 sec...
    //Request 201 -> no free thread! Order Service stops responding

    //Order Service is healthy, but it is now dead too, because all its threads are stuck
    // waiting. This is called a cascading failure. One slow service brings down the others.



        @Bean
        public Retryer retryer() {
           return new Retryer.Default(1000, 3000, 3);
        }
        //First request fails. for 1 sec Feign waits before retrying.
        //Second request also fails. feign waits for maxi 3 sec and retry again
        //max attempts it will try for three time

        // starts with a 1s wait, growing up to 3s, max 3 attempts in total (including the first)
        //If one microservice fails to respond temporarily, Feign tries calling it again instead
        // of immediately giving up.

        //"Retryer is used to retry failed HTTP requests between microservices. For example,
        // if Order Service calls Inventory Service and a temporary network issue occurs,
        // Feign can automatically retry the request. It helps handle temporary failures
        // and improves communication reliability."


        @Bean
        public RequestInterceptor authInterceptor() {
            return requestTemplate ->{
                requestTemplate.header(
                "demo-for-header", UUID.randomUUID().toString());
                //The header name contains spaces. That is not a valid HTTP header field name.
                //due to spaces we face 400 Bad Request.
            };
        }

        //A RequestInterceptor is used to modify an outgoing HTTP request before Feign
        // sends it to another microservice.

        //It allows us to automatically add headers or other request information
         // before sending an API request.

         //Suppose your Inventory Service only allows authenticated requests.
         //Your Order Service needs to send an authentication token with every request.
         //Instead of manually adding the token to every Feign method,wecan use RequestInterceptor.


        @Bean
        public ErrorDecoder errorDecoder() {
            return new InventaryErrorDecoder();
        }

        //ErrorDecoder is used to handle HTTP error responses received from another microservice
        //When another microservice returns an HTTP error, ErrorDecoder helps us convert that
         // error into a meaningful Java exception. like 400,401,500

        //we have to create one class in exception packeage
         //public class InventaryErrorDecoder implements ErrorDecoder {

    //    @Override
    //    public Exception decode(String s, Response response)
    //    {
    //        if(response.status()==404){
    //            return new RuntimeException("PRODUCT not found");
    //        }
    //        return new RuntimeException("Genric Error:"+response.status());
    //    }
    //
    //}


}
