package com.example.system.domain.request;

import lombok.Data;

@Data
public class UserRegisterRequest {

    private String account;

    private String password;
}
