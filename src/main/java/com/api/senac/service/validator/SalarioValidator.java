package com.api.senac.service.validator;

import org.springframework.stereotype.Component;

@Component
public class SalarioValidator implements FieldValidator<Double> {
    @Override
    public boolean isValid(Double value) {
        return value != null && value > 0;
    }
}
