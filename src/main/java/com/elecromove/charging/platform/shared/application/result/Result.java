package com.electromove.charging.platform.u202410105.shared.application.result;

import com.electromove.charging.platform.u202410105.shared.domain.exceptions.DomainException;

/**
 * Result of an application operation: either a successful value or a domain failure.
 * <p>
 * Application services return a {@code Result} instead of letting business errors escape. A transactional
 * service that returns a {@link Failure} must mark its transaction for rollback, so no partial change is
 * ever persisted.
 * </p>
 *
 * @param <T> the type of the successful value
 * @author Darnell Cuba
 */
public sealed interface Result<T> permits Result.Success, Result.Failure {

    /**
     * Successful result.
     *
     * @param value the resulting value
     * @param <T> the type of the value
     */
    record Success<T>(T value) implements Result<T> {
    }

    /**
     * Failed result.
     *
     * @param error the domain error that caused the failure
     * @param <T> the type of the expected value
     */
    record Failure<T>(DomainException error) implements Result<T> {
    }


    static <T> Result<T> success(T value) {
        return new Success<>(value);
    }

    /**
     * Creates a failed result.
     *
     * @param error the domain error
     * @param <T> the type of the expected value
     * @return the failed result
     */
    static <T> Result<T> failure(DomainException error) {
        return new Failure<>(error);
    }

    /**
     * Returns the successful value or throws the domain error of a failure.
     *
     * @return the successful value
     * @throws DomainException when the result is a failure
     */
    default T getOrThrow() {
        return switch (this) {
            case Success<T> success -> success.value();
            case Failure<T> failure -> throw failure.error();
        };
    }
}