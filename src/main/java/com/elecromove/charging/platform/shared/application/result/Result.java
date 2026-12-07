package com.elecromove.charging.platform.shared.application.result;

import com.elecromove.charging.platform.shared.domain.exceptions.DomainException;


public sealed interface Result<T> permits Result.Success, Result.Failure {


    record Success<T>(T value) implements Result<T> {
    }

    record Failure<T>(DomainException error) implements Result<T> {
    }


    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }


    static <T> Result<T> failure(DomainException error) {
        return new Failure<>(error);
    }


    default T getOrThrow() {
        return switch (this) {
            case Success<T> success -> success.value();
            case Failure<T> failure -> throw failure.error();
        };
    }
}