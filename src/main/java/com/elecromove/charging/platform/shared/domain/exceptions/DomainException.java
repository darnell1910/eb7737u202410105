package com.elecromove.charging.platform.shared.domain.exceptions;

import lombok.Getter;

import java.util.Arrays;


public abstract class DomainException extends RuntimeException {


    private final String messageKey;

    private final Object[] messageArguments;

    protected DomainException(String messageKey, Object... messageArguments) {
        super(messageKey);
        this.messageKey = messageKey;
        this.messageArguments = messageArguments == null ? new Object[0]
                : Arrays.stream(messageArguments).map(String::valueOf).toArray();
    }
}