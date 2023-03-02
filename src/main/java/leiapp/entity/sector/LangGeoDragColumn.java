package leiapp.entity.sector;

import leiapp.entity.geography.LangGeo;
import org.apache.wicket.extensions.markup.html.repeater.data.grid.ICellPopulator;
import org.apache.wicket.extensions.markup.html.repeater.data.table.AbstractColumn;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

/**
 * A column with a drag handle to move language geography entities.
 */
public class LangGeoDragColumn extends AbstractColumn<LangGeo, String> {
    /**
     * Creates a column with a drag handle for language geography entities.
     */
    public LangGeoDragColumn() {
        super(Model.of(""));
    }

    /**
     * Returns the CSS class of the column.
     *
     * @return A CSS class string.
     */
    @Override
    public String getCssClass() {
        return "column-1";
    }

    /**
     * Populates the current table cell item.
     *
     * @param item        item representing the current table cell being rendered
     * @param componentId id of the component used to render the cell
     * @param rowModel    model of the row item
     */
    @Override
    public void populateItem(Item<ICellPopulator<LangGeo>> item, String componentId, IModel<LangGeo> rowModel) {
        item.add(new DragHandlePanel(componentId, rowModel));
    }

    /**
     * A panel with a drag handle.
     */
    private static class DragHandlePanel extends Panel {
        /**
         * Creates a DragHandlePanel.
         *
         * @param id       component ID of the cell
         * @param rowModel row model
         */
        public DragHandlePanel(String id, IModel<LangGeo> rowModel) {
            super(id, rowModel);
        }

        /**
         * Called on component tag.
         *
         * @param tag component tag
         */
        @Override
        protected void onComponentTag(ComponentTag tag) {
            super.onComponentTag(tag);
            LangGeo langGeo = (LangGeo) getDefaultModelObject();

            tag.put("draggable", "true");
            tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')", langGeo.getId(),
                    langGeo.getClass().getSimpleName()));
            tag.put("class", "btn btn-info btn-sm");
            tag.put("onfocus", "this.blur()");
        }
    }
}
