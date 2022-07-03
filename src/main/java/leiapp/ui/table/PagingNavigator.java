package leiapp.ui.table;

import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.navigation.paging.AjaxPagingNavigation;
import org.apache.wicket.ajax.markup.html.navigation.paging.AjaxPagingNavigationIncrementLink;
import org.apache.wicket.ajax.markup.html.navigation.paging.AjaxPagingNavigationLink;
import org.apache.wicket.ajax.markup.html.navigation.paging.AjaxPagingNavigator;
import org.apache.wicket.markup.ComponentTag;
import org.apache.wicket.markup.html.WebMarkupContainer;
import org.apache.wicket.markup.html.link.AbstractLink;
import org.apache.wicket.markup.html.link.Link;
import org.apache.wicket.markup.html.list.LoopItem;
import org.apache.wicket.markup.html.navigation.paging.IPageable;
import org.apache.wicket.markup.html.navigation.paging.IPagingLabelProvider;
import org.apache.wicket.markup.html.navigation.paging.PagingNavigation;
import org.apache.wicket.markup.html.navigation.paging.PagingNavigationLink;

/**
 * An extended AjaxPagingNavigator with custom markup and style.
 */
public class PagingNavigator extends AjaxPagingNavigator {
    /**
     * Fixed view size.
     */
    private static final int VIEW_SIZE = 5;

    /**
     * The parent container.
     */
    WebMarkupContainer container;

    /**
     * Creates a paging navigator.
     *
     * @param id       ID of this navigator
     * @param pageable data table or data view that is paged
     */
    public PagingNavigator(String id, IPageable pageable) {
        super(id, pageable);
    }

    /**
     * Creates a paging navigator.
     *
     * @param id       ID of this navigator
     * @param pageable data table or data view that is paged
     */
    public PagingNavigator(String id, IPageable pageable, WebMarkupContainer container) {
        super(id, pageable);
        this.container = container;
    }

    /**
     * Creates a paging navigation with numbered page links.
     *
     * @param id            ID of this navigator
     * @param pageable      data table or data view that is paged
     * @param labelProvider provider for the label of this navigator
     * @return A new paging navigation.
     */
    @Override
    protected PagingNavigation newNavigation(String id, IPageable pageable, IPagingLabelProvider labelProvider) {
        PagingNavigation navigation = new AjaxPagingNavigation(id, pageable, labelProvider) {
            @Override
            protected Link<?> newPagingNavigationLink(String id, IPageable pageable, long pageIndex) {
                return new PagingNavigationLink<>(id, pageable, pageIndex) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        tag.put("class", "page-link");
                    }
                };
            }

            @Override
            protected LoopItem newItem(int iteration) {
                return new LoopItem(iteration) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);

                        if (iteration == pageable.getCurrentPage()) {
                            tag.put("class", "page-item disabled");
                        } else {
                            tag.put("class", "page-item");
                        }
                    }
                };
            }
        };

        navigation.setViewSize(VIEW_SIZE);
        return navigation;
    }

    /**
     * Creates a page link for decrement/increment items.
     *
     * @param id        ID of the link
     * @param pageable  data table or data view that is paged
     * @param increment the amount of incrementation
     * @return A page link.
     */
    @Override
    protected AbstractLink newPagingNavigationIncrementLink(String id, IPageable pageable, int increment) {
        return new AbstractLink(id + "ListItem") {
            @Override
            protected void onInitialize() {
                super.onInitialize();
                add(new AjaxPagingNavigationIncrementLink(id, pageable, increment) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        tag.put("class", "page-link");
                    }
                });
            }

            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);

                if (increment == -1 && pageable.getCurrentPage() == 0) {
                    tag.put("class", "page-item disabled");
                } else if (increment == 1 && pageable.getCurrentPage() == pageable.getPageCount() - 1) {
                    tag.put("class", "page-item disabled");
                } else {
                    tag.put("class", "page-item");
                }
            }
        };
    }

    /**
     * Creates a page link for first/last page items.
     *
     * @param id         ID of the link
     * @param pageable   data table or data view that is paged
     * @param pageNumber page to jump to
     * @return A page link.
     */
    protected AbstractLink newPagingNavigationLink(String id, IPageable pageable, int pageNumber) {
        return new AbstractLink(id + "ListItem") {
            @Override
            protected void onInitialize() {
                super.onInitialize();
                add(new AjaxPagingNavigationLink(id, pageable, pageNumber) {
                    @Override
                    protected void onComponentTag(ComponentTag tag) {
                        super.onComponentTag(tag);
                        tag.put("class", "page-link");
                    }
                });
            }

            @Override
            protected void onComponentTag(ComponentTag tag) {
                super.onComponentTag(tag);

                if (pageNumber == pageable.getCurrentPage()) {
                    tag.put("class", "page-item disabled");
                } else if (pageNumber == -1 && pageable.getCurrentPage() == pageable.getPageCount() - 1) {
                    tag.put("class", "page-item disabled");
                } else {
                    tag.put("class", "page-item");
                }
            }
        };
    }

    @Override
    protected void onAjaxEvent(AjaxRequestTarget target) {
        super.onAjaxEvent(target);

        if (container != null) {
            target.add(container);
        }
    }
}
