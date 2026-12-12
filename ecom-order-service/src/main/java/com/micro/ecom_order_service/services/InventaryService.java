package com.micro.ecom_order_service.services;


import com.micro.ecom_order_service.client.InventaryClient;
import com.micro.ecom_order_service.model.Inventary;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
public class InventaryService {

    private final InventaryClient inventaryClient;

    public InventaryService(InventaryClient inventaryClient) {
        this.inventaryClient = inventaryClient;
    }

    @Retryable(
            retryFor = { RuntimeException.class },
            maxAttempts = 3,  //maximum no of attempts (including first failure also)
            backoff = @Backoff(delay = 2000)) //backoff means//
    // delay (means before retrying after our first operation how much time we want to wait)

    @RateLimiter(name = "inventaryService", fallbackMethod = "rateLimitFallback")
    //if reqiest get rejected then we hava fallbackmethod and needs to define this mehto below

    @CircuitBreaker(name = "inventaryService", fallbackMethod = "circuitBreakerFallback")
    public Inventary getInventary(Long productid)
    {
        System.out.println("The RETRY PATTERN TEST for id"+productid);
        return inventaryClient.getInventary(productid);
    }

    public Inventary rateLimitFallback(Long productId, Throwable ex) {
        System.out.println("FALL BACK METHOD FOR RATE LIMITER");
        return new Inventary(productId,0);
    }

    public Inventary circuitBreakerFallback(Long productId, Throwable ex) {
        System.out.println("FALL BACK METHOD FOR Circuit breaker");
        return new Inventary(productId,0);
    }

    public Inventary timeLimitarFallback(Long productId, Throwable ex) {
        System.out.println("FALL BACK METHOD FOR Circuit breaker");
        return new Inventary(productId,0);
    }

}
