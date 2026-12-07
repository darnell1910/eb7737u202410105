package com.elecromove.charging.platform.shared.domain.exceptions;

public abstract class BusinessRuleViolationException extends DomainException {


    protected BusinessRuleViolationException(String messageKey, Object... messageArguments) {
        super(messageKey, messageArguments);
    }
}