package leiapp.entity.sector;

import leiapp.ui.tree.ISelectableTreeProvider;
import leiapp.ui.tree.SelectableTreeContent;
import org.apache.wicket.Component;
import org.apache.wicket.MarkupContainer;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxFallbackLink;
import org.apache.wicket.extensions.markup.html.repeater.tree.AbstractTree;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;

import java.util.Optional;

/**
 * A helper class to manage tree content and select state for sectors.
 */
public class SectorTreeContent extends SelectableTreeContent<Sector> {
    /**
     * A data table that is added to a request target.
     */
    private final LangGeoDataTable dataTable;

    /**
     * A container for data table controls.
     */
    private final WebMarkupContainer container;

    /**
     * Creates a manager for tree content.
     *
     * @param treeProvider a tree provider
     */
    public SectorTreeContent(ISelectableTreeProvider<Sector> treeProvider, LangGeoDataTable dataTable,
                                 WebMarkupContainer container) {
        super(treeProvider);
        this.dataTable = dataTable;
        this.container = container;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Component newContentComponent(String id, AbstractTree<Sector> tree, IModel<Sector> model) {
        return new SelectableFolder(id, tree, model) {
            SelectableFolder _this;

            @Override
            protected void onInitialize() {
                super.onInitialize();
                _this = this;
            }

            @Override
            protected Component newLabelComponent(String id, IModel<Sector> model) {
                Sector modelObject = model.getObject();
                String name = modelObject.getName();
                String labelString = "";

                if (modelObject.getType().equals(Sector.Type.DEFAULT)) {
                    labelString = "[?]";
                } else if (modelObject.getType().equals(Sector.Type.ROOT)) {
                    labelString = "[ROOT]";
                } else {
                    labelString = name;
                }

                return new Label(id, Model.of(labelString)).setEscapeModelStrings(false);
            }

            @Override
            protected MarkupContainer newLinkComponent(String id, IModel<Sector> model) {
                return new AjaxFallbackLink<Void>(id) {
                    @Override
                    protected void onInitialize() {
                        super.onInitialize();
                        add(new SectorTreeLinkDropBehavior(tree, dataTable, container));
                    }

                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        Sector modelObject = _this.getModelObject();

                        if (modelObject.getType().equals(Sector.Type.NORMAL)) {
                            tag.put("draggable", "true");
                        }

                        if (modelObject.getType().equals(Sector.Type.NORMAL)) {
                            tag.put("data-droppable", "true");
                        }

                        tag.put("ondragover", "event.preventDefault()");
                        tag.put("ondragstart", String.format("event.dataTransfer.setData('text/plain', '%s#%s')",
                                modelObject.getId(), modelObject.getClass().getSimpleName()));
                        tag.put("ondrop", "event.preventDefault();");
                    }

                    /**
                     * Determines if a link is enabled.
                     *
                     * @return True or false.
                     */
                    @Override
                    public boolean isEnabled() {
                        return isClickable();
                    }

                    @Override
                    public void onClick(Optional<AjaxRequestTarget> target) {
                        _this.onClick(target);
                    }
                };
            }
        };
    }
}
