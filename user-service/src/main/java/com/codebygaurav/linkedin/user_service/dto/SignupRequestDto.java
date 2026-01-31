package com.codebygaurav.linkedin.user_service.dto;

import lombok.Data;

@Data
public class SignupRequestDto {
    private String name;

    private String email;
    public String password;
}
