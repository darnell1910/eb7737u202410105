package com.elecromove.charging.platform.shared.domain.exceptions;

public class InvalidValueException extends DomainException {

    public InvalidValueException(String messageKey, Object... messageArguments) {
        super(messageKey, messageArguments);
    }
}