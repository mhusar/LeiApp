package leiapp.entity.bibliography.composite;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import leiapp.entity.bibliography.Bibliography;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.model.StringResourceModel;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * A panel containing a modal window dialog displaying bibliographic information.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BibliographyInformationMessagePanel extends ModalMessagePanel {
    /**
     * Creates a panel.
     */
    public BibliographyInformationMessagePanel() {
        super("bibliographyInformationMessagePanel", DialogType.OKAY);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("BibliographyInformationMessagePanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        // TODO: Port to new information class.
        Bibliography bibliography = (Bibliography) getDefaultModelObject();
        String information = "";
        ObjectMapper mapper = new ObjectMapper();
        String informationParameter = "";

        try {
            TypeReference<HashMap<String, String>> typeReference = new TypeReference<>() {
            };
            Map<String, String> informationMap = mapper.readValue(information, typeReference);
            informationParameter = createDefinitionListFromMap(informationMap);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return new StringResourceModel("BibliographyInformationMessagePanel.message", this, getDefaultModel())
                .setParameters(String.format("%s", informationParameter));
    }

    /**
     * Creates markup for a definition list from a map.
     *
     * @param map a map
     * @return A markup string.
     */
    private String createDefinitionListFromMap(Map<String, String> map) {
        StringBuilder definitionListString = new StringBuilder();
        String[] keys = map.keySet().toArray(new String[0]);

        Arrays.sort(keys);

        for (String key : keys) {
            String value = map.get(key);

            if (value != null && !value.isEmpty()) {
                String itemString = String.format("<dl>\n" +
                        "  <dt class=\"row\"><div class=\"col\">%s</div></dt>\n" +
                        "  <dd class=\"row\"><div class=\"col-1\"></div>" +
                        "<div class=\"col\">%s</div></dd>\n" +
                        "</dl>\n", key, value);

                definitionListString.append(itemString);
            }
        }

        if (definitionListString.toString().isEmpty()) {
            definitionListString.append(getString("BibliographyInformationMessagePanel.noInformation"));
        }

        return definitionListString.toString();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getConfirmationString() {
        return getString("Action.ok");
    }

    /**
     * Does nothing.
     */
    @Override
    public void onCancel() {
    }

    /**
     * Removes the author of the default model.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    @SuppressWarnings("unused")
    public void onConfirm(AjaxRequestTarget target) {
    }
}