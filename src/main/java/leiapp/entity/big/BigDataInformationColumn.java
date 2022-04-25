package leiapp.entity.big;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

/**
 * A column with able to show information in a popup.
 */
public class BigDataInformationColumn extends AbstractColumn<BigData, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public BigDataInformationColumn(IModel<String> displayModel) {
        super(displayModel);
    }

    /**
     * Returns a CSS class.
     *
     * @return A CSS class string.
     */
    @Override
    public String getCssClass() {
        return "w-5";
    }

    /**
     * Populates cell items with components.
     *
     * @param cellItem    cell item that is populated
     * @param componentId ID of the child component
     * @param rowModel    model of the row
     */
    @Override
    public void populateItem(Item<ICellPopulator<BigData>> cellItem, String componentId, IModel<BigData> rowModel) {
        cellItem.add(new InformationPanel(componentId, rowModel));
    }

    /**
     * A panel with a button able to show information in a popup.
     */
    private static class InformationPanel extends Panel {

        public InformationPanel(String id, IModel<BigData> model) {
            super(id, model);
            add(new AjaxLink<Void>("informationButton") {

                @Override
                public boolean isEnabled() {
                    String information = model.getObject().getInformation();
                    return information != null && information.length() > 2;
                }

                @Override
                public boolean isVisible() {
                    return isEnabled();
                }

                @Override
                public void onClick(AjaxRequestTarget target) {
                    BigDataInformationMessagePanel panel = (BigDataInformationMessagePanel) getPage()
                            .get("bigDataInformationMessagePanel");

                    panel.show(target, model);
                }
            });
        }
    }
}
