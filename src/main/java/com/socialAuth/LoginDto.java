package com.socialAuth;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class LoginDto {
    private String userName;
    private String password;
}

