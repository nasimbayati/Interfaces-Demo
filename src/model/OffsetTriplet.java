package src.model;

/**
 * A Triplet where the center is given, and neighbors are +/- 1 from center.
 * Example: center=10 -> [9, 10, 11]
 */
public class OffsetTriplet implements Triplet {
    private final int center;

    public OffsetTriplet(int center) {
        this.center = center;
    }

    @Override
    public int[] values() {
        return new int[] { center - 1, center, center + 1 };
    }

    @Override
    public String label() {
        return "OffsetTriplet(center=" + center + ")";
    }

    @Override
    public String toString() {
        int[] v = values();
        return label() + " -> " + v[0] + " " + v[1] + " " + v[2];
    }
}
