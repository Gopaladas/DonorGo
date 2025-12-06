package com.project.donorgo.controller;

import com.project.donorgo.model.UserModel;
import com.project.donorgo.service.RazorpayService;
import com.razorpay.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired
    private RazorpayService razorpayService;

    @PostMapping("/create-order")
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody UserModel userModel) throws Exception {
        Order order = razorpayService.createOrder(userModel);

        Map<String, Object> response = Map.of(
                "orderId", order.get("id"),
                "amount", order.get("amount"),
                "currency", order.get("currency"),
                "key", razorpayService.getKeyId() // send your keyId to frontend
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

}
