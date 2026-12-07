package com.elecromove.charging.platform.shared.domain.exceptions;

public abstract class ResourceConflictException extends DomainException {


    protected ResourceConflictException(String messageKey, Object... messageArguments) {
        super(messageKey, messageArguments);
    }
}