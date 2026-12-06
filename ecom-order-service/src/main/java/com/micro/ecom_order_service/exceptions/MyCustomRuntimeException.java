package com.micro.ecom_order_service.exceptions;

public class MyCustomRuntimeException extends RuntimeException{

    public MyCustomRuntimeException(String msg)
    {
        super(msg);
    }
}
