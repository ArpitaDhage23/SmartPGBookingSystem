package com.app.service;

import com.app.dto.request.UpdateProfileRequest;
import com.app.dto.response.ProfileResponse;

public interface ProfileService {

    ProfileResponse getProfile(Long id);

    ProfileResponse updateProfile(Long id, UpdateProfileRequest request);

}