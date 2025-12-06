package com.project.donorgo.service;

import com.project.donorgo.dto.UserUpdateRequest;
import com.project.donorgo.model.UserModel;
import com.project.donorgo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserModel updateUser(String email, UserUpdateRequest req) {
        UserModel user = userRepository.findByEmail(email);

        if (user == null) return null;

        if (req.getName() != null) user.setName(req.getName());
        if (req.getPhone() != null) user.setPhone(req.getPhone());
        if (req.getAddress() != null) user.setAddress(req.getAddress());
        if (req.getBloodGroup() != null) user.setBloodGroup(req.getBloodGroup());
        if(req.getIsDonor()!=null) user.setIsDonor(req.getIsDonor());
        return userRepository.save(user);
    }
}
