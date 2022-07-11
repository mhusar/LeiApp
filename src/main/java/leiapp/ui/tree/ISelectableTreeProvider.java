package leiapp.ui.tree;

import org.apache.wicket.extensions.markup.html.repeater.tree.ITreeProvider;
import org.apache.wicket.model.IModel;

/**
 * A tree provider interface for selectable trees.
 *
 * @param <T> entity type
 */
public interface ISelectableTreeProvider<T> extends ITreeProvider<T> {
    /**
     * Returns the model of the default selected node.
     *
     * @return A node that should always exist.
     */
    IModel<T> getDefaultSelected();
}
