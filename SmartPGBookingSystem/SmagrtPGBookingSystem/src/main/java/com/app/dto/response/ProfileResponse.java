package com.app.dto.response;

import com.app.enums.Gender;

import lombok.Data;

@Data
public class ProfileResponse {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private String phone;

    private Gender gender;

    private String address;
}