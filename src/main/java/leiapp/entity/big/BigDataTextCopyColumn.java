package leiapp.entity.big;

import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;

/**
 * A custom column with a button able to copy a BiG data text to the clipboard.
 */
public class BigDataTextCopyColumn extends AbstractColumn<BigData, String> {
    /**
     * Creates a column.
     *
     * @param displayModel title of the column
     */
    public BigDataTextCopyColumn(IModel<String> displayModel) {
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
        cellItem.add(new TextCopyPanel(componentId, rowModel));
    }

    /**
     * A panel with a button able to copy a BiG data text to the clipboard.
     */
    private static class TextCopyPanel extends Panel {
        /**
         * Creates a text copy panel.
         *
         * @param id    ID of the panel
         * @param model Big data model of a cell item
         */
        public TextCopyPanel(String id, final IModel<BigData> model) {
            super(id, model);

            add(new WebMarkupContainer("textCopyIcon") {
                @Override
                protected void onComponentTag(ComponentTag tag) {
                    super.onComponentTag(tag);
                    BigData bigDataObject = model.getObject();
                    String bigDataText = String.format("%s\t%d\t%s\t%s\t\t%s\t'%s\t%s\t%s", bigDataObject.getType(),
                            bigDataObject.getRowId(), t(bigDataObject.getSiglumInSource()),
                            t(bigDataObject.getLeiSiglum()), t(bigDataObject.getDating()),
                            t(bigDataObject.getLangGeoCode()), t(bigDataObject.getLangGeoArea()),
                            t(bigDataObject.getLangGeoPoint()));

                    tag.put("data-clipboard", bigDataText);
                }
            });
        }

        /**
         * Transforms a string.
         *
         * @param value a string value
         * @return Always returns a string different from "null".
         */
        private String t(String value) {
            if (value == null) {
                return "";
            }

            return value;
        }
    }
}
