package src.model;

/** Beginner-friendly interface for a triple of ints. */
public interface Triplet {
    /** Return the three values as an array [x, y, z]. */
    int[] values();

    /** Short label describing the instance. */
    String label();
}
