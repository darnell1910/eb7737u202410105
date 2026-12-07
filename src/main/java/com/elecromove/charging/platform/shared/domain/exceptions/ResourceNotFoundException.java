package com.elecromove.charging.platform.shared.domain.exceptions;

/**
 * Base exception raised when a required resource does not exist.
 * <p>Mapped to HTTP 404 (Not Found) by the interfaces layer.</p>
 *
 * @author Darnell Cuba
 */
public abstract class ResourceNotFoundException extends DomainException {

    /**
     * Creates the exception.
     *
     * @param messageKey the key of the internationalized message
     * @param messageArguments the arguments of the internationalized message
     */
    protected ResourceNotFoundException(String messageKey, Object... messageArguments) {
        super(messageKey, messageArguments);
    }
}