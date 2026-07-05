package utils;

import exception.validationException;

public interface Validation<T> {
    void validate(T value) throws validationException;

}
