package org.example.userauthservice.services;

import org.example.userauthservice.dtos.LoginResult;
import org.example.userauthservice.models.User;

public interface IAuthService {

    User signup(String name,String email,String password);

    LoginResult login(String email, String password);

    Boolean validateToken(String token);
}
