package src.model;

/** A Triplet where all positions share the same value. */
public class ConstantTriplet implements Triplet {
    private final int value;

    public ConstantTriplet(int value) {
        this.value = value;
    }

    @Override
    public int[] values() {
        return new int[] { value, value, value };
    }

    @Override
    public String label() {
        return "ConstantTriplet(value=" + value + ")";
    }

    @Override
    public String toString() {
        int[] v = values();
        return label() + " -> " + v[0] + " " + v[1] + " " + v[2];
    }
}
