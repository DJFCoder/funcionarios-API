package com.api.senac.service.validator;

import org.springframework.stereotype.Component;

@Component
public class StringFieldValidator implements FieldValidator<String> {
    @Override
    public boolean isValid(String value) {
        return value != null && !value.trim().isEmpty();
    }
}
