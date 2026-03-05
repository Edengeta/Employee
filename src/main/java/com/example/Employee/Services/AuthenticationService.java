package com.example.Employee.Services;

import com.example.Employee.Request.AuthenticationRequest;
import com.example.Employee.Request.RegisterRequest;
import com.example.Employee.ValidationDTO.AuthenticationResponse;

public interface AuthenticationService {
    void register(RegisterRequest input) throws Exception;
    AuthenticationResponse login(AuthenticationRequest request);
}
