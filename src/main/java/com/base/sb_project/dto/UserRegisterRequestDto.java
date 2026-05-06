package com.base.sb_project.dto;

import lombok.Data;

import java.util.Set;

@Data
public class UserRegisterRequestDto {

    private String username;
    private String email;
    private String password;
    private Set<String> role;
}
