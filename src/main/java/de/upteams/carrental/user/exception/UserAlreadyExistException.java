package de.upteams.carrental.user.exception;

import de.upteams.carrental.exception.handling.exceptions.common.RestApiException;
import org.springframework.http.HttpStatus;

public class UserAlreadyExistException extends RestApiException {

    public UserAlreadyExistException() {
        super(HttpStatus.CONFLICT, "User already exists");
    }
}
