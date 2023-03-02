package leiapp.entity.sector;

import java.util.Comparator;
import java.util.Objects;

/**
 * A comparator for sectors which sorts in ascending order.
 */
public class SectorComparator implements Comparator<Sector> {
    /**
     * Compares sector 1 with sector 2.
     *
     * @param sector1 sector 1
     * @param sector2 sector 2
     * @return The result.
     */
    @Override
    public int compare(Sector sector1, Sector sector2) {
        if (sector1.equals(sector2)) { // this case should be impossible
            return 0;
        }

        if (sector1.getType().equals(Sector.Type.DEFAULT)) {
            return 1;
        } else if (sector2.getType().equals(Sector.Type.DEFAULT)) {
            return -1;
        } else {
            return Objects.compare(sector1.getPath(), sector2.getPath(), Comparator.naturalOrder());
        }
    }

    @Override
    public boolean equals(Object other) {
        return false;
    }
}
