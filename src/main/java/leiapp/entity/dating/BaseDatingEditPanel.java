package leiapp.entity.dating;

import leiapp.entity.dating.util.DatingUtil;
import leiapp.ui.panel.ModalFormPanel;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.authorization.Action;
import org.apache.wicket.authroles.authorization.strategies.role.annotations.AuthorizeAction;
import org.apache.wicket.markup.html.form.*;
import org.apache.wicket.model.CompoundPropertyModel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.util.ListModel;

import java.util.List;

/**
 * A panel containing a modal window dialog to create or edit dating objects.
 */
@AuthorizeAction(action = Action.RENDER, roles = {"SIGNED_IN"})
public class BaseDatingEditPanel extends ModalFormPanel<Dating> {
    /**
     * Creates a modal window with a form.
     *
     * @param id ID of the panel
     */
    public BaseDatingEditPanel(String id) {
        super(id, DialogType.CONFIRM_CANCEL);

        // start 1
        DatingPreModifierDropDownChoice start1PreModifierChoice = new DatingPreModifierDropDownChoice("start1.preModifier", getPreModifierChoices(),
                getPreModifierRenderer());
        DatingModifierDropDownChoice start1ModifierChoice = new DatingModifierDropDownChoice("start1.modifier", getModifierChoices(),
                getModifierRenderer());
        NumberTextField<Integer> start1Param1TextField = new NumberTextField<>("start1.param1", Integer.class);
        NumberTextField<Integer> start1Param2TextField = new NumberTextField<>("start1.param2", Integer.class);
        NumberTextField<Integer> start1Param3TextField = new NumberTextField<>("start1.param3", Integer.class);

        // start 2
        DatingPreModifierDropDownChoice start2PreModifierChoice = new DatingPreModifierDropDownChoice("start2.preModifier", getPreModifierChoices(),
                getPreModifierRenderer());
        DatingModifierDropDownChoice start2ModifierChoice = new DatingModifierDropDownChoice("start2.modifier", getModifierChoices(),
                getModifierRenderer());
        NumberTextField<Integer> start2Param1TextField = new NumberTextField<>("start2.param1", Integer.class);
        NumberTextField<Integer> start2Param2TextField = new NumberTextField<>("start2.param2", Integer.class);
        NumberTextField<Integer> start2Param3TextField = new NumberTextField<>("start2.param3", Integer.class);

        // end 1
        DatingPreModifierDropDownChoice end1PreModifierChoice = new DatingPreModifierDropDownChoice("end1.preModifier", getPreModifierChoices(),
                getPreModifierRenderer());
        DatingModifierDropDownChoice end1ModifierChoice = new DatingModifierDropDownChoice("end1.modifier", getModifierChoices(),
                getModifierRenderer());
        NumberTextField<Integer> end1Param1TextField = new NumberTextField<>("end1.param1", Integer.class);
        NumberTextField<Integer> end1Param2TextField = new NumberTextField<>("end1.param2", Integer.class);
        NumberTextField<Integer> end1Param3TextField = new NumberTextField<>("end1.param3", Integer.class);

        // end 2
        DatingPreModifierDropDownChoice end2PreModifierChoice = new DatingPreModifierDropDownChoice("end2.preModifier", getPreModifierChoices(),
                getPreModifierRenderer());
        DatingModifierDropDownChoice end2ModifierChoice = new DatingModifierDropDownChoice("end2.modifier", getModifierChoices(),
                getModifierRenderer());
        NumberTextField<Integer> end2Param1TextField = new NumberTextField<>("end2.param1", Integer.class);
        NumberTextField<Integer> end2Param2TextField = new NumberTextField<>("end2.param2", Integer.class);
        NumberTextField<Integer> end2Param3TextField = new NumberTextField<>("end2.param3", Integer.class);

        CheckBox isUncertainCheckBox = new CheckBox("isUncertain");
        CheckBox specificationRequiredCheckBox = new CheckBox("specificationRequired");

        getForm().add(start1PreModifierChoice);
        getForm().add(start1ModifierChoice);
        getForm().add(start1Param1TextField);
        getForm().add(start1Param2TextField);
        getForm().add(start1Param3TextField);
        getForm().add(start2PreModifierChoice);
        getForm().add(start2ModifierChoice);
        getForm().add(start2Param1TextField);
        getForm().add(start2Param2TextField);
        getForm().add(start2Param3TextField);
        getForm().add(end1PreModifierChoice);
        getForm().add(end1ModifierChoice);
        getForm().add(end1Param1TextField);
        getForm().add(end1Param2TextField);
        getForm().add(end1Param3TextField);
        getForm().add(end2PreModifierChoice);
        getForm().add(end2ModifierChoice);
        getForm().add(end2Param1TextField);
        getForm().add(end2Param2TextField);
        getForm().add(end2Param3TextField);
        getForm().add(isUncertainCheckBox);
        getForm().add(specificationRequiredCheckBox);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getTitleString() {
        return getString("DatingEditPanel.title");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected String getConfirmationString() {
        return getString("Action.save");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onCancel(AjaxRequestTarget target) {
        hide(target);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onConfirm(AjaxRequestTarget target, Form<?> form) {
        Dating dating = (Dating) form.getDefaultModelObject();

        if (dating.getStart2().getModifier() == null) {
            dating.setStart2(null);
        }

        if (dating.getEnd1().getModifier() == null) {
            dating.setEnd1(null);
        }

        if (dating.getEnd2().getModifier() == null) {
            dating.setEnd2(null);
        }

        DatingUtil.applyDatingString(dating);
        DatingUtil.applyOrderString(dating);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void onError(AjaxRequestTarget target, Form<?> form) {
    }

    /**
     * {@inheritDoc}
     */
    public void show(AjaxRequestTarget target, CompoundPropertyModel<Dating> model) {
        if (model.getObject() == null) {
            model.setObject(new Dating());
            model.getObject().setIsUncertain(false);
            model.getObject().setSpecificationRequired(false);
        }

        if (model.getObject().getStart1() == null) {
            model.getObject().setStart1(new SingleDating());
        }

        if (model.getObject().getStart2() == null) {
            model.getObject().setStart2(new SingleDating());
        }

        if (model.getObject().getEnd1() == null) {
            model.getObject().setEnd1(new SingleDating());
        }

        if (model.getObject().getEnd2() == null) {
            model.getObject().setEnd2(new SingleDating());
        }

        getForm().setDefaultModel(model);
        target.add(this);
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal({backdrop: 'static'});");
        target.appendJavaScript("jQuery('#" + modalWindowId + "').modal('show');");
    }

    /**
     * A drop-down choice for dating modifiers.
     */
    private static class DatingModifierDropDownChoice extends DropDownChoice<DatingModifier.Modifier> {
        /**
         * Creates a drop-down choice for dating modifiers.
         *
         * @param id       ID of the drop-down choice
         * @param choices  a list of choices
         * @param renderer a renderer
         */
        public DatingModifierDropDownChoice(String id,
                                            IModel<? extends List<? extends DatingModifier.Modifier>> choices,
                                            IChoiceRenderer<? super DatingModifier.Modifier> renderer) {
            super(id, choices, renderer);
        }
    }

    /**
     * A drop-down choice for dating pre-modifiers.
     */
    private static class DatingPreModifierDropDownChoice extends DropDownChoice<DatingModifier.PreModifier> {
        /**
         * Creates a drop-down choice for dating pre-modifiers.
         *
         * @param id       ID of the drop-down choice
         * @param choices  a list of choices
         * @param renderer a renderer
         */
        public DatingPreModifierDropDownChoice(String id,
                                               IModel<? extends List<? extends DatingModifier.PreModifier>> choices,
                                               IChoiceRenderer<? super DatingModifier.PreModifier> renderer) {
            super(id, choices, renderer);
        }
    }

    /**
     * Returns a list of possible dating modifier choices.
     *
     * @return A list of modifiers.
     */
    IModel<? extends List<? extends DatingModifier.Modifier>> getModifierChoices() {
        return new ListModel<>(DatingModifier.modifiersOrdered);
    }

    /**
     * Returns a renderer for dating modifiers.
     *
     * @return A renderer.
     */
    IChoiceRenderer<? super DatingModifier.Modifier> getModifierRenderer() {
        return new ChoiceRenderer<>() {
            @Override
            public Object getDisplayValue(DatingModifier.Modifier modifier) {
                return getString(String.format("DatingModifier.%s", modifier.name()));
            }

            @Override
            public String getIdValue(DatingModifier.Modifier modifier, int index) {
                return super.getIdValue(modifier, index);
            }
        };
    }

    /**
     * Returns a list of possible dating pre-modifier choices.
     *
     * @return A list of pre-modifiers.
     */
    IModel<? extends List<? extends DatingModifier.PreModifier>> getPreModifierChoices() {
        return new ListModel<>(DatingModifier.preModifiersOrdered);
    }

    /**
     * Returns a renderer for dating pre-modifiers.
     *
     * @return A renderer.
     */
    IChoiceRenderer<? super DatingModifier.PreModifier> getPreModifierRenderer() {
        return new ChoiceRenderer<>() {
            @Override
            public Object getDisplayValue(DatingModifier.PreModifier preModifier) {
                return getString(String.format("DatingModifier.%s", preModifier.name()));
            }

            @Override
            public String getIdValue(DatingModifier.PreModifier preModifier, int index) {
                return super.getIdValue(preModifier, index);
            }
        };
    }
}
