package com.socialAuth;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class RegisterDto {
    private String userName;
    private String userEmail;
    private String password;
}
