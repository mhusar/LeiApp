package leiapp.entity.big;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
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

            add(new AjaxLink<Void>("textCopyIcon") {
                @Override
                public void onClick(AjaxRequestTarget target) {
                    BigData bigDataObject = model.getObject();
                    String bigDataText = String.format("%d\t%s", bigDataObject.getRowId(), bigDataObject.getStampId());
                    System.err.println(bigDataText);
                    String javaScript = String.format("navigator.clipboard.writeText(\"%s\").then(function() {});",
                            bigDataText);
                    System.err.println(javaScript);

                    target.appendJavaScript(javaScript);
                }
            });
        }
    }
}
