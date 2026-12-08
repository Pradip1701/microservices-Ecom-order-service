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
        return new RuntimeException("Genric Error:"+response.status());
    }

}
