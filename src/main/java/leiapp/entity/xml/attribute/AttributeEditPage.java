package leiapp.entity.xml.attribute;

import leiapp.auth.WebSession;
import leiapp.entity.xml.tag.Tag;
import leiapp.ui.label.TitleLabel;
import leiapp.ui.page.BasePage;
import leiapp.ui.panel.FeedbackPanel;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeInstantiation;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.List;

/**
 * A page containing an attribute list and an attribute edit form.
 */
@AuthorizeInstantiation("SIGNED_IN")
public class AttributeEditPage extends BasePage {
    /**
     * Model of the edited attribute object.
     */
    private final CompoundPropertyModel<Attribute> model;

    /**
     * Parent tag of attributes.
     */
    private final IModel<Tag> tagModel;

    /**
     * Creates an attribute edit page.
     */
    public AttributeEditPage(IModel<Tag> tagModel) {
        List<Attribute> allAttributes = new AttributeService(tagModel.getObject()).getAll();
        this.tagModel = tagModel;

        if (allAttributes.isEmpty()) {
            Attribute attribute = new Attribute();

            // set parent tag
            attribute.setTag(tagModel.getObject());

            model = new CompoundPropertyModel<>(attribute);
        } else {
            model = new CompoundPropertyModel<>(allAttributes.get(0));
        }
    }

    /**
     * Called when an attribute edit page is initialized.
     */
    @Override
    protected void onInitialize() {
        super.onInitialize();
        MarkupContainer feedbackPanel = new FeedbackPanel();

        add(new TitleLabel(getString("AttributeEditPage.header")));
        add(feedbackPanel);
        add(new AttributeEditPanel(model, tagModel));
        add(new AttributeListViewPanel(model, tagModel));
        add(new AddAttributeButton());
    }

    /**
     * A button which starts the creation of a new attribute.
     */
    private final class AddAttributeButton extends AjaxLink<Void> {
        /**
         * Creates an add attribute button.
         */
        private AddAttributeButton() {
            super("addAttributeButton");
        }

        /**
         * Called on button click.
         *
         * @param target target that produces an Ajax response
         */
        @Override
        public void onClick(AjaxRequestTarget target) {
            MarkupContainer attributeEditPage = findParent(AttributeEditPage.class);
            MarkupContainer attributeListViewPanel = (AttributeListViewPanel) attributeEditPage
                    .get("attributeListViewPanel");
            MarkupContainer feedbackPanel = (FeedbackPanel) attributeEditPage.get("feedbackPanel");
            Component attributeListView = new AttributeListViewPanel.AttributeListView(new Model<>(new Attribute()),
                    tagModel);
            MarkupContainer attributeEditPanel = (AttributeEditPanel) attributeEditPage.get("attributeEditPanel");
            Attribute attribute = new Attribute();

            // set parent tag
            attribute.setTag(tagModel.getObject());

            Component attributeEditForm = new AttributeEditForm(new CompoundPropertyModel<>(attribute), tagModel);

            target.add(attributeListViewPanel.addOrReplace(attributeListView));
            target.add(attributeEditPanel.addOrReplace(attributeEditForm));
            target.focusComponent(attributeEditForm.get("name"));
            WebSession.get().clearFeedbackMessages();
            target.add(feedbackPanel);
        }
    }
}
