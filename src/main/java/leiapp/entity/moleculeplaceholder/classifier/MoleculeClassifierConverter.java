package leiapp.entity.moleculeplaceholder.classifier;

import org.apache.wicket.util.convert.ConversionException;
import org.apache.wicket.util.convert.IConverter;

import java.util.List;
import java.util.Locale;

/**
 * An object to text converter for molecules.
 */
public class MoleculeClassifierConverter implements IConverter<MoleculeClassifier> {
    /**
     * Converts a string to an object.
     *
     * @param value  a string value
     * @param locale a locale
     * @return A molecule or null.
     * @throws ConversionException thrown when conversion fails
     */
    @Override
    public MoleculeClassifier convertToObject(String value, Locale locale) throws ConversionException {
        if (value.equals("")) {
            return null;
        }

        List<MoleculeClassifier> classifiers = new MoleculeClassifierService()
                .findByIdentifier(Integer.valueOf(value));

        if (classifiers.isEmpty()) {
            return null;
        } else {
            return classifiers.get(0);
        }
    }

    /**
     * Converts an object to a string.
     *
     * @param classifier a classifier
     * @param locale     a locale
     * @return A string.
     */
    @Override
    public String convertToString(MoleculeClassifier classifier, Locale locale) {
        if (classifier == null) {
            return "";
        }

        return String.valueOf(classifier.getIdentifier());
    }
}