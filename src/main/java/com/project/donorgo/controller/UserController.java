package com.project.donorgo.controller;

import com.project.donorgo.dto.UserResponse;
import com.project.donorgo.dto.UserUpdateRequest;
import com.project.donorgo.model.UserModel;
import com.project.donorgo.repository.UserRepository;
import com.project.donorgo.service.RazorpayService;
import com.project.donorgo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RazorpayService razorpayService;

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public Map<String, Object> registerUser(@RequestBody Map<String, Object> body) throws Exception {

        String name = (String) body.get("name");
        String email = (String) body.get("email");
        String password = (String) body.get("password");
        String phone = (String) body.get("phone");
        Boolean isDonor = (Boolean) body.get("isDonor");
        String bloodGroup = (String) body.get("bloodGroup");
        String address = (String) body.get("address");

        // Razorpay fields (always required because payment is mandatory)
        String razorpayOrderId = (String) body.get("razorpay_order_id");
        String razorpayPaymentId = (String) body.get("razorpay_payment_id");
        String razorpaySignature = (String) body.get("razorpay_signature");

        // If user selected donor option → blood group must be given
        if (isDonor && (bloodGroup == null || bloodGroup.isBlank())) {
            return Map.of("status", "error", "message", "Blood group is required for donors");
        }

        UserModel user = new UserModel();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);
        user.setPhone(phone);
        user.setAddress(address);

        user.setIsDonor(isDonor);
        user.setBloodGroup(isDonor ? bloodGroup : null);

        // Verify payment signature
        boolean valid = razorpayService.verifySignature(razorpayOrderId, razorpayPaymentId, razorpaySignature);

        if (!valid) {
            user.setPaymentStatus("FAILED");
            userRepository.save(user);
            return Map.of("status", "error", "message", "Payment verification failed");
        }

        user.setPaymentStatus("PAID");
        user.setRazorpayOrderId(razorpayOrderId);
        user.setRazorpayPaymentId(razorpayPaymentId);

        userRepository.save(user);
        return Map.of("status", "ok", "userId", user.getId());
    }



    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> data) {

        String email = data.get("email");
        String password = data.get("password");

        UserModel user = userRepository.findByEmail(email);
        System.out.println(user.getAddress());
        if (user == null) {
            return ResponseEntity.ok(Map.of(
                    "status", "error",
                    "message", "User not found!"
            ));
        }

        if (!user.getPassword().equals(password)) {
            return ResponseEntity.ok(Map.of(
                    "status", "error",
                    "message", "Incorrect password!"
            ));
        }

        return ResponseEntity.ok(Map.of(
                "status", "ok",
                "user", user
        ));
    }

    @GetMapping("/me/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        UserModel user = userRepository.findByEmail(email);

        if (user == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        return ResponseEntity.ok(user);
    }

    @GetMapping("/users")
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private UserResponse convertToResponse(UserModel user) {
        return new UserResponse(
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getAddress(),
                user.getIsDonor(),
                user.getBloodGroup()
        );
    }

    @PutMapping("/update/{email}")
    public ResponseEntity<?> updateUser(
            @PathVariable String email,
            @RequestBody UserUpdateRequest req) {

        UserModel updated = userService.updateUser(email, req);

        if (updated == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        return ResponseEntity.ok(updated);
    }



}
