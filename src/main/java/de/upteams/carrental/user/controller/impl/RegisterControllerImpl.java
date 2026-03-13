package de.upteams.carrental.user.controller.impl;

import de.upteams.carrental.user.controller.interfaces.RegisterControllerApi;
import de.upteams.carrental.user.dto.request.UserCreateDto;
import de.upteams.carrental.user.dto.response.UserCreateResponseDto;
import de.upteams.carrental.user.dto.response.UserResponseDto;
import de.upteams.carrental.user.service.impl.UserRegisterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class RegisterControllerImpl implements RegisterControllerApi {

    private final UserRegisterService service;

    @Override
    public UserCreateResponseDto register(UserCreateDto registerUser) {
        return service.register(registerUser);
    }

    @Override
    public UserResponseDto confirmRegistration(String code) {
        return service.confirmRegistration(code);
    }
}
