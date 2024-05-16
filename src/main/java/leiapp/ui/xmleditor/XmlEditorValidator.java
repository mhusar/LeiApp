package leiapp.ui.xmleditor;

import leiapp.entity.xml.document.Document;
import leiapp.entity.xml.document.DocumentProfile;
import leiapp.entity.xml.document.DocumentService;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.FormComponent;
import org.apache.wicket.markup.html.form.validation.AbstractFormValidator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import javax.xml.XMLConstants;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import java.io.IOException;
import java.io.StringReader;
import java.net.URL;
import java.util.List;

/**
 * A validator for XML editors.
 */
public class XmlEditorValidator extends AbstractFormValidator {
    /**
     * Form components.
     */
    private final FormComponent<?>[] components;

    /**
     * Creates an XML editor validator
     *
     * @param xmlEditor an XML editor
     */
    public XmlEditorValidator(XmlEditor xmlEditor) {
        components = new FormComponent<?>[]{xmlEditor};
    }

    /**
     * Returns an array of dependent form components.
     *
     * @return Form components.
     */
    @Override
    public FormComponent<?>[] getDependentFormComponents() {
        return components;
    }

    /**
     * Validates the form.
     *
     * @param form a form
     */
    @Override
    public void validate(Form<?> form) {
        XmlEditor xmlEditor = (XmlEditor) components[0];
        String convertedInput = xmlEditor.getConvertedInput();

        if (convertedInput != null) {
            DocumentProfile.Profile documentProfile = xmlEditor.getDocumentProfile();
            List<Document> documents = new DocumentService().findByProfile(documentProfile);

            if (documents.size() > 0) {
                Document document = documents.get(0);
                SchemaFactory factory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
                URL resource = getClass().getResource("/WEB-INF/schema/tei_lite.xsd");
                String template = document.getTemplate();

                if (template.contains("%s")) {
                    String[] templateLines = template.split("\\r?\\n");
                    String xmlString = String.format(template, convertedInput);
                    int lineDifference = 0;

                    for (int i=0; i < templateLines.length; i++) {
                        if (templateLines[i].equals("%s")) {
                            lineDifference = i;
                        }
                    }

                    try {
                        Schema schema = factory.newSchema(resource);
                        Validator validator = schema.newValidator();

                        validator.validate(new StreamSource(new StringReader(xmlString)));
                    } catch (IOException e) {
                        e.printStackTrace();
                    } catch (SAXException e) {
                        System.err.println(xmlString);
                        SAXParseException saxParseException = (SAXParseException) e;
                        String id = xmlEditor.getId();
                        String label = xmlEditor.getLabel().getObject();
                        int lineNumber = saxParseException.getLineNumber() - lineDifference;
                        int columnNumber = saxParseException.getColumnNumber();
                        String message = saxParseException.getMessage().replace("\"http://www.tei-c.org/ns/1.0\":",
                                "");

                        form.error(String.format("Field: %s (“%s”), lineNumber: %d, columnNumber: %d; %s", id,
                                label, lineNumber, columnNumber, message));
                    }
                }
            }
        }
    }
}
