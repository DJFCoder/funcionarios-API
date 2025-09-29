package com.api.senac.service.validator;

public interface FieldValidator<T> {
    boolean isValid(T value);
}
