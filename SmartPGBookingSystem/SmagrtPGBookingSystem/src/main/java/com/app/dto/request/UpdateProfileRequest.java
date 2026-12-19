package com.app.dto.request;

import com.app.enums.Gender;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private String firstName;

    private String lastName;

    private String phone;

    private Gender gender;

    private String address;
}