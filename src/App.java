package src;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import src.cli.Args;
import src.model.Triplet;
import src.model.OffsetTriplet;
import src.model.ConstantTriplet;

public class App {

    // Simple in-memory collection (we store as Object to demo casting).
    private static final List<Object> items = new ArrayList<>();

    public static void main(String[] args) {
        if (args.length == 0) {
            help();
            return;
        }

        String cmd = args[0].toLowerCase();
        switch (cmd) {
            case "demo":
                // demo [seed]
                Integer seed = (args.length >= 2) ? Args.tryParseInt(args[1]) : null;
				demo(seed);
				break;

            case "add":
                // add offset <center>
                // add constant <value>
                if (args.length < 3) {
                    System.out.println("Usage:");
                    System.out.println("  add offset <center>");
                    System.out.println("  add constant <value>");
                    return;
                }
                handleAdd(args[1], args[2]);
                break;

            case "list":
                list();
                break;

            default:
                System.out.println("Unknown command: " + cmd);
                help();
        }
    }

    private static void help() {
        System.out.println("Usage: java -cp bin src.App <command> [args]");
        System.out.println("Commands:");
        System.out.println("  demo [seed]         Run a short polymorphism demo (optional random seed).");
        System.out.println("  add offset <center> Add an OffsetTriplet.");
        System.out.println("  add constant <v>    Add a ConstantTriplet.");
        System.out.println("  list                List all Triplets (via interface casting).");
    }

    private static void demo(Integer seed) {
        Random rnd = (seed == null) ? new Random() : new Random(seed);
        int center = 50 + rnd.nextInt(51);   // 50..100
        int value  = 10 + rnd.nextInt(10);   // 10..19

        Object a = new OffsetTriplet(center);
        Object b = new ConstantTriplet(value);

        // Store as Object to show casting to interface later
        items.clear();
        items.add(a);
        items.add(b);

        System.out.println("== DEMO ==");
        // Iterate and cast to the interface to invoke interface methods
        for (Object o : items) {
            if (o instanceof Triplet) {
                Triplet t = (Triplet) o;      // cast to interface
                int[] v = t.values();         // interface method
                System.out.println(t.toString());
                // Simple check: center equals middle of array for OffsetTriplet
                if (t instanceof OffsetTriplet) {
                    System.out.println("  (middle is " + v[1] + ", neighbors +/-1)");
                } else if (t instanceof ConstantTriplet) {
                    System.out.println("  (all three equal " + v[0] + ")");
                }
            } else {
                System.out.println("Unknown object: " + o);
            }
        }
    }

    private static void handleAdd(String type, String numStr) {
		Integer parsed = Args.tryParseInt(numStr);
		if (parsed == null) {
			System.out.println("Not a valid integer: " + numStr);
			return;
		}
		int n = parsed;

		switch (type.toLowerCase()) {
			case "offset":
				items.add(new OffsetTriplet(n));
				System.out.println("Added: OffsetTriplet(" + n + ")");
				break;
			case "constant":
				items.add(new ConstantTriplet(n));
				System.out.println("Added: ConstantTriplet(" + n + ")");
				break;
			default:
				System.out.println("Unknown type: " + type);
		}
	}


    private static void list() {
        if (items.isEmpty()) {
            System.out.println("(no items yet; try `add` or `demo`)");
            return;
        }
        for (Object o : items) {
            if (o instanceof Triplet) {
                Triplet t = (Triplet) o;
                System.out.println(t.toString());
            } else {
                System.out.println("Non-Triplet object: " + o);
            }
        }
    }
}
