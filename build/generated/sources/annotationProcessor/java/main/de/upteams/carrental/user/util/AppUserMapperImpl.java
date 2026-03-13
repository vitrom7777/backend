package de.upteams.carrental.user.util;

import de.upteams.carrental.user.dto.response.UserResponseDto;
import de.upteams.carrental.user.entity.AppUser;
import de.upteams.carrental.user.entity.ConfirmationStatus;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-13T11:57:23+0100",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.13.jar, environment: Java 17.0.18 (Amazon.com Inc.)"
)
@Component
public class AppUserMapperImpl implements AppUserMapper {

    @Override
    public UserResponseDto mapEntityToDto(AppUser entity) {
        if ( entity == null ) {
            return null;
        }

        String email = null;
        String role = null;
        ConfirmationStatus confirmationStatus = null;

        email = entity.getEmail();
        if ( entity.getRole() != null ) {
            role = entity.getRole().name();
        }
        confirmationStatus = entity.getConfirmationStatus();

        UserResponseDto userResponseDto = new UserResponseDto( email, role, confirmationStatus );

        return userResponseDto;
    }
}
