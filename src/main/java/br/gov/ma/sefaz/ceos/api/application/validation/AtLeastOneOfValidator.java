package br.gov.ma.sefaz.ceos.api.application.validation;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.BeanWrapperImpl;

public class AtLeastOneOfValidator implements ConstraintValidator<AtLeastOneOf, Object> {

    private String[] fields;

    @Override
    public void initialize(AtLeastOneOf constraintAnnotation) {
        this.fields = constraintAnnotation.fields();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        var beanWrapper = new BeanWrapperImpl(value);

        for (String fieldName : fields) {
            Object fieldValue = beanWrapper.getPropertyValue(fieldName);
            if (fieldValue instanceof String strValue) {
                if (!strValue.isBlank()) {
                    return true;
                }
            } else if (fieldValue != null) {
                return true;
            }
        }


        context.disableDefaultConstraintViolation();
        context.buildConstraintViolationWithTemplate(
                "É obrigatório fornecer um dos seguintes filtros: " + String.join(", ", fields)
        ).addConstraintViolation();

        return false;
    }
}