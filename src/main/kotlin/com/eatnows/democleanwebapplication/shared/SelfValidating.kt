package com.eatnows.democleanwebapplication.shared

import jakarta.validation.ConstraintViolation
import jakarta.validation.ConstraintViolationException
import jakarta.validation.Validation
import jakarta.validation.Validator

abstract class SelfValidating<T> {
    private val validator: Validator = Validation.buildDefaultValidatorFactory().validator

    protected fun validateSelf() {
        val validations: Set<ConstraintViolation<T>> = validator.validate(this as T)
        if (validations.isNotEmpty()) {
            throw ConstraintViolationException(validations)
        }
    }
}
