package org.snigdha.practice.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.snigdha.practice.annotation.ValidEnum;

import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

public class ValidEnumValidator implements ConstraintValidator<ValidEnum, String> {

    private Set<String> acceptedValues;
    private String messageTemplate;

    @Override
    public void initialize(ValidEnum annotation) {
        acceptedValues = new HashSet<>();
        Class<? extends Enum<?>> enumClass = annotation.value();
        String enumValueField = annotation.enumValueField();

        if (enumValueField.isEmpty()) {
            // Default: use Enum.name()
            for (Enum<?> e : enumClass.getEnumConstants()) {
                acceptedValues.add(e.name());
            }
        } else {
            // Use custom field via getter
            try {
                Method method = enumClass.getMethod(enumValueField);
                for (Enum<?> e : enumClass.getEnumConstants()) {
                    Object val = method.invoke(e);
                    if (val != null) {
                        acceptedValues.add(val.toString());
                    }
                }
            } catch (Exception ex) {
                throw new IllegalArgumentException(
                        "Invalid enumValueField: " + enumValueField + " for enum " + enumClass, ex
                );
            }
        }

        messageTemplate = annotation.message().replace("{allowedValues}", acceptedValues.toString());
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return true; // let @NotNull handle nulls if needed
        }

        boolean valid = acceptedValues.contains(value);

        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(messageTemplate)
                    .addConstraintViolation();
        }

        return valid;
    }
}
