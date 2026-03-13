package de.upteams.carrental.user.controller.impl;

import de.upteams.carrental.user.controller.interfaces.UserApi;
import de.upteams.carrental.user.dto.response.UserResponseDto;
import de.upteams.carrental.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST Controller that receives http-requests for various operations with Employees
 */
@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserApi {

    /**
     * Service for various operations with Employees
     */
    private final UserService service;

    @Override
    public List<UserResponseDto> getAll() {
        return service.getAll();
    }
}
