package com.pshu.app.auth.application.mapper;

import com.pshu.app.auth.api.dto.RegisterResponse;
import com.pshu.app.user.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthMapper {

    public RegisterResponse toUserRegisterResponse(User user) {
        if (user == null) {
            return null;
        }

        return new RegisterResponse(
                user.getId(),
                user.getCustomerId(),
                user.getUsername(),
                user.getEmail()
        );
    }
}