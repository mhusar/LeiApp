package leiapp.ui.xmleditor;

import leiapp.entity.diaphasia.Diaphasia;
import leiapp.entity.diaphasia.DiaphasiaChoiceBuilder;
import leiapp.entity.grammcat.GrammCat;
import leiapp.entity.grammcat.GrammCatChoiceBuilder;
import leiapp.entity.xml.attribute.Attribute;
import leiapp.entity.xml.tag.Tag;
import leiapp.ui.panel.FeedbackPanel;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.NumberTextField;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.list.Loop;
import org.apache.wicket.markup.html.list.LoopItem;
import org.apache.wicket.markup.html.panel.Fragment;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;

import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * A form panel for a tag.
 */
public class TagFormPanel extends ModalFormPanel<TagFormPanel.FormData> {
    /**
     * The current XML editor.
     */
    private XmlEditor xmlEditor;

    /**
     * Creates a tag form panel.
     */
    public TagFormPanel() {
        super("tagFormPanel", DialogType.CONFIRM_CANCEL);

        try {
            FormData formData = new FormData(new Tag(), new ArrayList<>());

            getForm().setDefaultModel(new Model<>(formData));
        } catch (NoSuchMethodException | InvocationTargetException | InstantiationException
                | IllegalAccessException e) {
            e.printStackTrace();
        }

        FeedbackPanel feedbackPanel = new FeedbackPanel();
        Loop loop = new FragmentLoop(0);

        setOutputMarkupId(true);
        getForm().add(feedbackPanel);
        getForm().add(loop);
    }

    /**
     * Sets the current XML editor.
     *
     * @param xmlEditor an XML editor
     */
    public void setXmlEditor(XmlEditor xmlEditor) {
        this.xmlEditor = xmlEditor;
    }

    /**
     * Creates a label.
     *
     * @param label a label string
     * @param markupId a markup ID
     * @return A label.
     */
    private Label label(String label, String markupId) {
        return new Label("label", label) {
            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);
                tag.put("for", markupId);
            }
        };
    }

    /**
     * Creates a string from an object.
     *
     * @param object an object
     * @return A string.
     */
    private String toString(Object object) {
        if (object instanceof Diaphasia) {
            return ((Diaphasia) object).getAbbreviation();
        } else if (object instanceof GrammCat) {
            return ((GrammCat) object).getAbbreviation();
        } else if (object instanceof Integer) {
            return ((Integer) object).toString();
        } else if (object instanceof String) {
            return (String) object;
        }

        throw new IllegalArgumentException();
    }

    /**
     * Shows the panel.
     *
     * @param target target that produces an Ajax response
     * @param model  model of the default object model
     */
    @Override
    public void show(AjaxRequestTarget target, CompoundPropertyModel<FormData> model) {
        super.show(target, model);
        getForm().setDefaultModel(model);
        getForm().get("loop").replaceWith(new FragmentLoop(model.getObject().attributes.size()));
    }

    /**
     * Returns the title string.
     *
     * @return A string.
     */
    @Override
    protected String getTitleString() {
        return getString("TagFormPanel.title");
    }

    /**
     * Returns the confirmation string of the save button.
     *
     * @return A string.
     */
    @Override
    protected String getConfirmationString() {
        return getString("Action.save");
    }

    /**
     * Called on cancel.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    protected void onCancel(AjaxRequestTarget target) {
    }

    /**
     * Called on confirm.
     *
     * @param target target that produces an Ajax response
     * @param form   form of the modal window
     */
    @Override
    protected void onConfirm(AjaxRequestTarget target, Form<?> form) {
        FormData formData = (FormData) form.getDefaultModelObject();
        List<Attribute> attributes = formData.attributes;
        Tag tag = formData.tag;
        Map<Attribute, String> attributeValuesMap = new TreeMap<>();

        for (int i = 0; i < attributes.size(); i++) {
            Attribute attribute = attributes.get(i);
            Object instance;

            switch (i) {
                case 0:
                    instance = formData.property1;
                    break;
                case 1:
                    instance = formData.property2;
                    break;
                case 2:
                    instance = formData.property3;
                    break;
                case 3:
                    instance = formData.property4;
                    break;
                case 4:
                    instance = formData.property5;
                    break;
                default:
                    throw new IllegalArgumentException();
            }

            String value = toString(instance);

            if (value.length() > 0) {
                attributeValuesMap.put(attribute, value);
            }
        }

        xmlEditor.insertTag(tag, attributeValuesMap, target);
    }

    /**
     * Called on error.
     *
     * @param target target that produces an Ajax response
     * @param form   form of the modal window
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
    }

    /**
     * A loop for fragments.
     */
    public class FragmentLoop extends Loop {
        /**
         * Creates a loop for fragments.
         *
         * @param size Size of the loop.
         */
        public FragmentLoop(int size) {
            super("loop", size);
        }

        /**
         * Populates a loop item.
         *
         * @param loopItem a loop item
         */
        @Override
        protected void populateItem(LoopItem loopItem) {
            IModel<?> defaultModel = TagFormPanel.this.getForm().getDefaultModel();
            List<Attribute> attributes = ((FormData) defaultModel.getObject()).attributes;
            Attribute attribute = attributes.get(loopItem.getIndex());
            String property = "property" + (loopItem.getIndex() + 1);
            Class<?> propertyClass = attribute.getAttributeClass();
            PropertyModel<FormData> propertyModel = new PropertyModel<>(defaultModel, property);

            setupLoopItem(loopItem, attribute, propertyModel, propertyClass);
        }

        /**
         * Sets up a loop item.
         *
         * @param loopItem      a loop item
         * @param attribute     an attribute
         * @param model         a property model
         * @param propertyClass a property class
         */
        private void setupLoopItem(LoopItem loopItem, Attribute attribute, IModel<?> model, Class<?> propertyClass) {
            if (propertyClass.equals(Diaphasia.class)) {
                loopItem.add(new DiaphasiaFragment("fragment", "diaphasiaFragment", attribute, model));
            } else if (propertyClass.equals(GrammCat.class)) {
                loopItem.add(new GrammCatFragment("fragment", "grammCatFragment", attribute, model));
            } else if (propertyClass.equals(Integer.class)) {
                loopItem.add(new IntegerFragment("fragment", "integerFragment", attribute, model));
            } else if (propertyClass.equals(String.class)) {
                loopItem.add(new StringFragment("fragment", "stringFragment", attribute, model));
            }
        }
    }

    /**
     * A class to store form data of a tag form panel.
     */
    public static class FormData implements Serializable {
        /**
         * The selected tag.
         */
        public final Tag tag;

        /**
         * Attributes of the tag.
         */
        public final List<Attribute> attributes;

        /**
         * Property 1.
         */
        public Object property1;

        /**
         * Property 2.
         */
        public Object property2;

        /**
         * Property 3.
         */
        public Object property3;

        /**
         * Property 4.
         */
        public Object property4;

        /**
         * Property 5.
         */
        public Object property5;

        /**
         * Creates a form data instance.
         *
         * @param tag        the selected tag
         * @param attributes attributes of the tag
         * @throws NoSuchMethodException     throws a NoSuchMethodException
         * @throws InvocationTargetException throws a InvocationTargetException
         * @throws InstantiationException    throws a InstantiationException
         * @throws IllegalAccessException    throws a IllegalAccessException
         */
        public FormData(Tag tag, List<Attribute> attributes) throws NoSuchMethodException, InvocationTargetException,
                InstantiationException, IllegalAccessException {
            this.tag = tag;
            this.attributes = attributes;

            for (int i = 0; i < attributes.size(); i++) {
                Attribute attribute = attributes.get(i);
                Class<?> attributeClass = attribute.getAttributeClass();
                Constructor<?> constructor = attributeClass.getConstructor();
                Object instance = constructor.newInstance();

                switch (i) {
                    case 0:
                        property1 = instance;
                        break;
                    case 1:
                        property2 = instance;
                        break;
                    case 2:
                        property3 = instance;
                        break;
                    case 3:
                        property4 = instance;
                        break;
                    case 4:
                        property5 = instance;
                        break;
                    default:
                        throw new IllegalArgumentException();
                }
            }
        }
    }

    /**
     * A fragment for diaphasia data.
     */
    private class DiaphasiaFragment extends Fragment {
        @SuppressWarnings("unchecked")
        public DiaphasiaFragment(String id, String markupId, Attribute attribute, IModel<?> model) {
            super(id, markupId, TagFormPanel.this);
            String componentMarkupId = markupId + "-" + attribute.getName();

            add(label(attribute.getName(), componentMarkupId));
            add(new DiaphasiaChoiceBuilder("diaphasia", (IModel<Diaphasia>) model).build()
                    .setMarkupId(componentMarkupId));
        }
    }

    /**
     * A fragment for grammatical category data.
     */
    private class GrammCatFragment extends Fragment {
        @SuppressWarnings("unchecked")
        public GrammCatFragment(String id, String markupId, Attribute attribute, IModel<?> model) {
            super(id, markupId, TagFormPanel.this);
            String componentMarkupId = markupId + "-" + attribute.getName();

            add(label(attribute.getName(), componentMarkupId));
            add(new GrammCatChoiceBuilder("grammCat", (IModel<GrammCat>) model).build()
                    .setMarkupId(componentMarkupId));
        }
    }

    /**
     * A fragment for integer data.
     */
    private class IntegerFragment extends Fragment {
        @SuppressWarnings("unchecked")
        public IntegerFragment(String id, String markupId, Attribute attribute, IModel<?> model) {
            super(id, markupId, TagFormPanel.this);
            String componentMarkupId = markupId + "-" + attribute.getName();

            add(label(attribute.getName(), componentMarkupId));
            add(new NumberTextField<>("integer", (IModel<Integer>) model).setMarkupId(componentMarkupId));
        }
    }

    /**
     * A fragment for string data.
     */
    private class StringFragment extends Fragment {
        public StringFragment(String id, String markupId, Attribute attribute, IModel<?> model) {
            super(id, markupId, TagFormPanel.this);
            String componentMarkupId = markupId + "-" + attribute.getName();

            add(label(attribute.getName(), componentMarkupId));
            add(new TextField<>("string", model).setMarkupId(componentMarkupId));
        }
    }
}
