package com.app.serviceImpl;

import org.springframework.stereotype.Service;

import com.app.dto.request.UpdateProfileRequest;
import com.app.dto.response.ProfileResponse;
import com.app.entity.User;
import com.app.repository.UserRepository;
import com.app.service.ProfileService;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;

    public ProfileServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public ProfileResponse getProfile(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        return mapToResponse(user);
    }

    @Override
    public ProfileResponse updateProfile(Long id, UpdateProfileRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setAddress(request.getAddress());

        User updatedUser = userRepository.save(user);

        return mapToResponse(updatedUser);
    }

    private ProfileResponse mapToResponse(User user) {

        ProfileResponse response = new ProfileResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setGender(user.getGender());
        response.setAddress(user.getAddress());

        return response;
    }
}