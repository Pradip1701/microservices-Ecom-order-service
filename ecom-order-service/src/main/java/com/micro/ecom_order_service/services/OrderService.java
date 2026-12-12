package com.micro.ecom_order_service.services;

import com.micro.ecom_order_service.client.InventaryClient;
import com.micro.ecom_order_service.exceptions.MyCustomRuntimeException;
import com.micro.ecom_order_service.model.Inventary;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
//import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

//    @Autowired
//    private RestTemplate restTemplate;

    @Autowired
    private RestClient restClient;

    @Autowired
    private InventaryService inventaryService;

    @Autowired
    private InventaryClient inventaryClient;
    //Here Spring creates the Feign proxy for InventaryClient and puts it in the container.
    // When it builds your class, it sees @Autowired on that field and fills it with the proxy.
    // After that, inventaryClient.someMethod() calls the proxy, which sends the HTTP request.

    public String placeOrder(Long id)
    {
//       String response= restTemplate.getForObject(url:"http://localhost:8080/inventary/"
//            +id,String.class);
//        return "IN STOCK".equals(response) ? "order placed succesfully" : "out of stock";

//          String response=restClient.get()
//                  .uri("http://localhost:8080/inventary/"+id)
//                  .retrieve()
//                  .body(String.class);

        //return "IN STOCK".equals(response) ? "order placed succesfully" : "out of stock";


        //here if also use make use of ResponseEntity when we want responsestaus,responseheader
        //then we can make use of toEntity insted of body
//        ResponseEntity<String> response=restClient.get()
//                .uri("http://localhost:8080/inventary/"+id)
//                .retrieve()
//                .toEntity(String.class);
//
//        return "IN STOCK".equals(response.getBody()) ? "order placed succesfully" : "out of stock";

        // if we want Inventary class objec then follw belwo
//        ResponseEntity<Inventary> entity=restClient.get()
//                .uri("http://localhost:8080/inventary/"+id)
//                .retrieve()
//                .toEntity(Inventary.class);
//
//        updateInventary(entity.getBody());



        //if we want to handle custom exception then we have status and exchangemethod
//        ResponseEntity<Inventary> entity=restClient.get()
//                .uri("http://localhost:8080/inventary/"+id)
//                .retrieve()
//                .onStatus(HttpStatusCode::is4xxClientError,((request,response)-> {
//                    throw new MyCustomRuntimeException("Inventory service error for custom exception: "
//                            + response.getStatusCode());
//                }))
//                .toEntity(Inventary.class);
//
//        updateInventary(entity.getBody());
//
//        return entity.getBody()!=null && entity.getBody().getQuantity()>0? "order placed succesfully"
//                : "product out of stock";



        //below code for feighclient

       // Inventary inventary= inventaryClient.getInventary(id);

        //updateInventary(inventary);

//        return inventary.getQuantity()>0? "order placed succesfully"
//                : "product out of stock";

        //FOR better readability we create separate service as inventaryservice in this appli
        //in that write one method as getInventary and in it we call above code
        //and here call that method

        //use below code just for resilence and fault tolerance

        Inventary inventary1=inventaryService.getInventary(id);
        updateInventary(inventary1);
        return inventary1.getQuantity()>0? "order placed succesfully"
                : "product out of stock";

    }

    private void updateInventary(Inventary inventary) {

        inventary.setQuantity(inventary.getQuantity()-1);
//        restClient.put()
//                .uri("http://localhost:8080/inventary")
//                .body(inventary)
//                .retrieve()
//                .toBodilessEntity();

        //using fegin client
        String res=inventaryClient.updateInventary(inventary);
    }
}