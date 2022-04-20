package leiapp.entity.author.constraint;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.TYPE;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

/**
 * An annotation for special constraints of author names.
 */
@Constraint(validatedBy = {AuthorNameConstraintValidator.class})
@Retention(RUNTIME)
@Target({TYPE})
public @interface AuthorNameConstraint {
    String message() default "An author name has at least a first name or a last name.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
