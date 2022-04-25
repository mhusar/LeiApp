package leiapp.entity.big;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import leiapp.ui.panel.ModalMessagePanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.model.StringResourceModel;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * A panel containing a modal window dialog displaying bibliography information.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BigDataBibliographyMessagePanel extends ModalMessagePanel {
    /**
     * Creates a panel.
     */
    public BigDataBibliographyMessagePanel() {
        super("bigDataBibliographyMessagePanel", DialogType.OKAY);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String getTitleString() {
        return getString("BigDataBibliographyMessagePanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public StringResourceModel getMessageModel() {
        BigData bigData = (BigData) getDefaultModelObject();
        String bibliography = bigData.getBibliography();
        ObjectMapper mapper = new ObjectMapper();
        String bibliographyParameter = "";

        try {
            TypeReference<HashMap<String, String>> typeReference = new TypeReference<>() {
            };
            Map<String, String> bibliographyMap = mapper.readValue(bibliography, typeReference);
            bibliographyParameter = createDefinitionListFromMap(bibliographyMap);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        return new StringResourceModel("BigDataBibliographyMessagePanel.message", this, getDefaultModel())
                .setParameters(String.format("%s", bibliographyParameter));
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
            definitionListString.append(getString("BigDataBibliographyMessagePanel.noInformation"));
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