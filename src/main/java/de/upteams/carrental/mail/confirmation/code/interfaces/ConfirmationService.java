package de.upteams.carrental.mail.confirmation.code.interfaces;

import de.upteams.carrental.mail.confirmation.code.ConfirmationCode;
import de.upteams.carrental.user.entity.AppUser;
import de.upteams.carrental.user.exception.UserConfirmationException;

/**
 * Service for various operations with Confirmation Codes
 */
public interface ConfirmationService {

    String generateConfirmationCode(AppUser user);

    ConfirmationCode generateConfirmation(AppUser user);

    String regenerateCode(AppUser existingUser);

    ConfirmationCode getConfirmationIfValidOrThrow(String code) throws UserConfirmationException;

    void removeToken(ConfirmationCode code);
}
