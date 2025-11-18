package com.dezhong.adx.rtb.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EnumCheck.EnumTypeCheckValidator.class)
public @interface EnumCheck {

    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    Class<? extends Enum<?>> enumClass();

    String enumMethod();


    class EnumTypeCheckValidator implements ConstraintValidator<EnumCheck, Enum<?>> {

        private Class<? extends Enum<?>> enumClass;
        private String enumMethod;


        @Override
        public void initialize(EnumCheck enumCheck) {
            enumMethod = enumCheck.enumMethod();
            enumClass = enumCheck.enumClass();
        }

        @Override
        public boolean isValid(Enum value, ConstraintValidatorContext context) {
            if (value == null) {
                return Boolean.FALSE;
            }

            if (enumClass == null || enumMethod == null) {
                return Boolean.FALSE;
            }

            Class<?> valueClass = value.getClass();

            try {
                Method method = enumClass.getMethod(enumMethod, valueClass);
                if (!Boolean.TYPE.equals(method.getReturnType()) && !Boolean.class.equals(method.getReturnType())) {
                    throw new RuntimeException(String.format("%s method return is not boolean type in the %s class", enumMethod, enumClass));
                }

                if (!Modifier.isStatic(method.getModifiers())) {
                    throw new RuntimeException(String.format("%s method is not static method in the %s class", enumMethod, enumClass));
                }

                Boolean result = (Boolean) method.invoke(null, value);
                return result != null && result;
            } catch (NoSuchMethodException | SecurityException e) {
                throw new RuntimeException(String.format("This %s(%s) method does not exist in the %s", enumMethod, valueClass, enumClass), e);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        }
    }

}
