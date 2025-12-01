package org.snigdha.practice.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.snigdha.practice.validator.ValidEnumValidator;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = {ValidEnumValidator.class})
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidEnum {

    String message() default "must be one of {allowedValues}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * The enum class to validate against.
     */
    Class<? extends Enum<?>> value();

    /**
     * (Optional) field in the enum to use instead of name().
     * Example: if enum has a field "code".
     */
    String enumValueField() default "";
}
