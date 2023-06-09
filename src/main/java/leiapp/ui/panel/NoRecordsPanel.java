package leiapp.ui.panel;

import org.apache.wicket.AttributeModifier;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.panel.Panel;
import org.apache.wicket.markup.repeater.data.IDataProvider;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.ResourceModel;

/**
 * A panel which displays a "no records found" message when there is no data.
 */
public class NoRecordsPanel extends Panel {
    /**
     * Default message model taken from data table.
     */
    private static final IModel<String> DEFAULT_MESSAGE_MODEL = new ResourceModel("datatable.no-records-found");

    /**
     * A data provider used to check the number of found entries.
     */
    private final IDataProvider<?> dataProvider;

    /**
     * Creates a no records panel.
     *
     * @param dataProvider a data provider
     * @param colspan      number of columns
     */
    public NoRecordsPanel(final IDataProvider<?> dataProvider, Integer colspan) {
        this(dataProvider, DEFAULT_MESSAGE_MODEL, colspan);
    }

    /**
     * Creates a no records panel.
     *
     * @param dataProvider a data provider
     * @param messageModel model that will be used to display the "no records found" message
     * @param colspan      number of columns
     */
    public NoRecordsPanel(final IDataProvider<?> dataProvider, final IModel<String> messageModel, Integer colspan) {
        super("noRecordsPanel");
        this.dataProvider = dataProvider;

        WebMarkupContainer td = new WebMarkupContainer("td");
        add(td);

        td.add(AttributeModifier.replace("colspan", String.valueOf(colspan)));
        td.add(new Label("msg", messageModel));
    }

    /**
     * Only shows this toolbar when there are no rows
     */
    @Override
    protected void onConfigure() {
        super.onConfigure();
        setVisible(dataProvider.size() == 0);
    }
}
