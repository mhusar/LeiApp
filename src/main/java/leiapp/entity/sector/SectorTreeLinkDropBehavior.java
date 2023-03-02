package leiapp.entity.sector;

import leiapp.entity.geography.LangGeo;
import leiapp.entity.geography.LangGeoService;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.ajax.AjaxEventBehavior;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.attributes.AjaxRequestAttributes;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.request.Request;

import java.util.List;

/**
 * Adds a behavior to tree links to be able to react to drop events.
 */
public class SectorTreeLinkDropBehavior extends AjaxEventBehavior {
    /**
     * A tree for sectors.
     */
    private final AbstractTree<Sector> tree;

    /**
     * A data table that is added to a request target.
     */
    private final LangGeoDataTable dataTable;

    /**
     * A container for data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a behavior.
     *
     * @param tree a tree for sectors
     * @param dataTable a data table for sectors
     * @param container a parent container
     */
    public SectorTreeLinkDropBehavior(AbstractTree<Sector> tree, LangGeoDataTable dataTable,
                                      WebMarkupContainer container) {
        super("drop");
        this.tree = tree;
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * Called when an event occurs.
     *
     * @param target target that produces an Ajax response
     */
    @Override
    protected void onEvent(AjaxRequestTarget target) {
        Request request = getComponent().getRequest();
        String data = request.getRequestParameters().getParameterValue("data").toString();

        if (data.contains("#")) {
            onSourceDestinationEvent(target, data);
        } else if (data.equals("langGeos")) {
            onLangGeoMoveEvent(target);
        }
    }

    /**
     * Called when multiple language geography objects are dragged with a drag handle to a destination sector.
     *
     * @param target target that produces an Ajax response
     */
    protected void onLangGeoMoveEvent(AjaxRequestTarget target) {
        SelectableTreeContent<?>.SelectableFolder folder = getComponent()
                .findParent(SelectableTreeContent.SelectableFolder.class);
        Sector destination = (Sector) folder.getModelObject();
        LangGeoService langGeoService = new LangGeoService();
        List<Item<LangGeo>> rowItems = dataTable.getRowItems();

        for (Item<LangGeo> rowItem : rowItems) {
            LangGeo langGeo = rowItem.getModelObject();

            if (langGeo.getSelected()) {
                langGeo.setSector(destination);
                langGeo.setSelected(false);
                langGeoService.merge(langGeo);
            }
        }

        target.add(dataTable);
        target.add(container);
    }

    /**
     * Called when something is dragged from a source to a destination.
     *
     * @param target target that produces an Ajax response
     * @param data   data of the drop event
     */
    protected void onSourceDestinationEvent(AjaxRequestTarget target, String data) {
        Integer sourceId = Integer.valueOf(data.split("#")[0]);
        String sourceClassName = data.split("#")[1];
        SelectableTreeContent<?>.SelectableFolder folder = getComponent()
                .findParent(SelectableTreeContent.SelectableFolder.class);
        Sector destination = (Sector) folder.getModelObject();

        if (sourceClassName.equals(LangGeo.class.getSimpleName())) {
            LangGeo source = new LangGeoService().find(sourceId);

            if (addLangGeoToSector(source, destination)) {
                target.add(dataTable);
                target.add(container);
            }
        } else if (sourceClassName.equals(Sector.class.getSimpleName())) {
            Sector source = new SectorService().find(sourceId);

            if (moveSectorToSector(source, destination)) {
                target.add(tree);
            }
        }
    }

    /**
     * Modifies Ajax request attributes.
     *
     * @param attributes Ajax request attributes
     */
    @Override
    protected void updateAjaxAttributes(AjaxRequestAttributes attributes) {
        super.updateAjaxAttributes(attributes);
        StringBuilder buffer = new StringBuilder();

        buffer.append("const dataTransfer = attrs.event.originalEvent.dataTransfer;");
        buffer.append("return { data: (!dataTransfer ? '' : dataTransfer.getData('text/plain')) };");
        attributes.getDynamicExtraParameters().add(buffer);
    }

    /**
     * Adds a sector to a sector.
     *
     * @param source      a source sector
     * @param destination a destination sector
     * @return True if it worked, false otherwise.
     */
    private boolean addLangGeoToSector(LangGeo source, Sector destination) {
        if (source.getSector().equals(destination) || destination.getType().equals(Sector.Type.ROOT)) {
            return false;
        }

        source.setSector(destination);
        source.setSelected(false);
        new LangGeoService().merge(source);
        return true;
    }

    /**
     * Moves a source sector to a destination sector.
     *
     * @param source      a source sector
     * @param destination a destination sector
     * @return True if it worked, false otherwise.
     */
    private boolean moveSectorToSector(Sector source, Sector destination) {
        SectorService sectorService = new SectorService();
        Sector parent = sectorService.getParent(source);

        if (source.getType().equals(Sector.Type.DEFAULT) || source.getType().equals(Sector.Type.ROOT)
                || destination.getType().equals(Sector.Type.DEFAULT)) {
            return false;
        }

        if (source.equals(destination) || (parent != null && parent.equals(destination))
                || sectorService.isChildOfParent(destination, source)) {
            return false;
        }

        sectorService.removeFromParent(source);
        sectorService.addToParent(source, destination);
        return true;
    }
}
