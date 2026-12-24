package com.profile.profile.template;

import com.profile.profile.request.LoginRequest;
import com.profile.profile.response.LoginResponse;

public interface LoginService {
    public LoginResponse login(LoginRequest loginRequest);

    public boolean checkUserExists(String userName);
}
