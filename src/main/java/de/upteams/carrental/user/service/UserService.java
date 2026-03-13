package de.upteams.carrental.user.service;

import de.upteams.carrental.user.dto.response.UserResponseDto;
import de.upteams.carrental.user.entity.AppUser;

import java.util.List;
import java.util.Optional;

/**
 * Service for various operations with Employees
 */
public interface UserService {

    AppUser saveOrUpdate(AppUser user);

    Optional<AppUser> getByEmail(String email);

    AppUser getByEmailOrThrow(String email);

    AppUser getByIdOrThrow(String id);

    List<UserResponseDto> getAll();
}
