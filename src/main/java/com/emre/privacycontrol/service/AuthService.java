package com.emre.privacycontrol.service;

import com.emre.privacycontrol.dto.request.LoginRequestDto;
import com.emre.privacycontrol.dto.response.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto request);
}
