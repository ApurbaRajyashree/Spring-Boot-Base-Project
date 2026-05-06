package com.base.sb_project.service;



import com.base.sb_project.dto.LoginRequestDto;
import com.base.sb_project.dto.UserRegisterRequestDto;
import com.base.sb_project.security.jwt.JwtAuthenticationResponse;

import java.nio.file.attribute.UserPrincipalNotFoundException;

public interface UserService {
    void registerUser(UserRegisterRequestDto registerRequestDto);
    JwtAuthenticationResponse login(LoginRequestDto loginRequestDto) throws UserPrincipalNotFoundException;
}
