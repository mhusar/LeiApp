package leiapp.entity.author.constraint;

import leiapp.entity.author.authorname.AuthorName;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * A validator for special constraints of author names.
 */
public class AuthorNameConstraintValidator implements ConstraintValidator<AuthorNameConstraint, AuthorName> {
    /**
     * {@inheritDoc}
     */
    @Override
    public void initialize(AuthorNameConstraint constraintAnnotation) {
    }

    @Override
    public boolean isValid(AuthorName authorName, ConstraintValidatorContext constraintValidatorContext) {
        if (authorName == null) {
            return true;
        }

        return authorName.getFirstName() != null || authorName.getLastName() != null;
    }
}
