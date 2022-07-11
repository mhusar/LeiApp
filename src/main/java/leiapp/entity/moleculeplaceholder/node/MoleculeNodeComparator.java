package leiapp.entity.moleculeplaceholder.node;

import java.util.Comparator;
import java.util.Objects;

/**
 * A comparator for molecule nodes which sorts in ascending order.
 */
public class MoleculeNodeComparator implements Comparator<MoleculePlaceholderNode> {
    /**
     * Compares node 1 with node 2.
     *
     * @param node1 node 1
     * @param node2 node 2
     * @return The result.
     */
    @Override
    public int compare(MoleculePlaceholderNode node1, MoleculePlaceholderNode node2) {
        if (node1.equals(node2)) { // this case should be impossible
            return 0;
        }

        if (node1.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
            return 1;
        } else if (node2.getType().equals(MoleculePlaceholderNode.Type.DEFAULT)) {
            return -1;
        } else {
            if (node1.getNumbering() != null || node2.getNumbering() != null) { // compare numbering
                return Objects.compare(node1.getNumbering(), node2.getNumbering(), (n1, n2) -> {
                    if (n1 == null) {
                        return 1;
                    } else if (n2 == null) {
                        return -1;
                    } else {
                        return n1.compareTo(n2);
                    }
                });
            } else { // compare identifiers
                int result = node1.getClassifier().getIdentifier().compareTo(node2.getClassifier().getIdentifier());

                if (result != 0) {
                    return result;
                } else { // compare differentiators if needed
                    return Objects.compare(node1.getDifferentiator(), node2.getDifferentiator(), (d1, d2) -> {
                        if (d1 == null) {
                            return 1;
                        } else if (d2 == null) {
                            return -1;
                        } else {
                            return d1.compareTo(d2);
                        }
                    });
                }
            }
        }
    }

    @Override
    public boolean equals(Object other) {
        return false;
    }
}
