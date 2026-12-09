package com.micro.ecom_order_service.exceptions;

import feign.Response;
import feign.codec.ErrorDecoder;

public class InventaryErrorDecoder implements ErrorDecoder {

    @Override
    public Exception decode(String s, Response response)
    {
        if(response.status()==404){
            return new RuntimeException("PRODUCT not found");
        }

        if (response.status() == 400) {
            return new RuntimeException("Invalid request to Inventory Service");
        }

        if (response.status() == 500) {
            return new RuntimeException("Inventory Service internal error");
        }

        return new RuntimeException("Genric Error:"+response.status());
    }

}
