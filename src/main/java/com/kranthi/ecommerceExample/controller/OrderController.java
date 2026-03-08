package com.kranthi.ecommerceExample.controller;

import com.kranthi.ecommerceExample.model.dto.OrderRequest;
import com.kranthi.ecommerceExample.model.dto.OrderResponse;
import com.kranthi.ecommerceExample.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class OrderController {
    @Autowired
    OrderService service;

    @PostMapping("orders/place")
    public ResponseEntity<OrderResponse> placeOrder( @RequestBody OrderRequest orderRequest){
        OrderResponse orderResponse = service.placeOrder(orderRequest);
        return new ResponseEntity<>(orderResponse, HttpStatus.ACCEPTED);

    }
    @GetMapping("orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders(){
        List<OrderResponse> orderResponses = service.getAllOrderResponses();
        return new ResponseEntity<>(orderResponses,HttpStatus.OK);
    }

}
