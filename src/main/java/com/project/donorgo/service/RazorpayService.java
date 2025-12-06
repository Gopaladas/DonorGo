package com.project.donorgo.service;

import com.project.donorgo.model.UserModel;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
public class RazorpayService {

    @Value("${razorpay.key_id}")
    private String keyId;

    @Value("${razorpay.key_secret}")
    private String keySecret;

    public Order createOrder(UserModel user) throws Exception {
        RazorpayClient client = new RazorpayClient(keyId, keySecret);
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", 100*100); // amount in paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", user.getEmail());
        orderRequest.put("payment_capture", 1);
        return client.orders.create(orderRequest);
    }

    // Verify signature: compare HMAC_SHA256(orderId + "|" + paymentId) with signature
    public boolean verifySignature(String orderId, String paymentId, String signature) throws Exception {
        String payload = orderId + "|" + paymentId;
        Mac sha256Hmac = Mac.getInstance("HmacSHA256");
        SecretKeySpec keySpec = new SecretKeySpec(keySecret.getBytes(), "HmacSHA256");
        sha256Hmac.init(keySpec);
        byte[] hash = sha256Hmac.doFinal(payload.getBytes());
        String generatedSignature = bytesToHex(hash);
        // Razorpay signature is hex string lowercase - compare lowercase
        return generatedSignature.equalsIgnoreCase(signature);
    }

    private String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public String getKeyId() { return keyId; }
}
