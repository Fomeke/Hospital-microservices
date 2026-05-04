package cl.hospital.paciente.validation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = RunValidator.class)/* cuando se use la anotacion crea el puente que retorna el isValid de la clase */
@Target({ElementType.METHOD, ElementType.FIELD})/* te permite usarlo arriba de los atributos kekw */
@Retention(RetentionPolicy.RUNTIME)/* hace uqe la anotacion funcione siempre que este corriendo la app y a tiempo real */
public @interface ValidRun {
    String message() default "El RUN ingresado es incorrecto";

    Class<?>[] groups() default{};

    Class<? extends Payload>[] payload() default {};
}
