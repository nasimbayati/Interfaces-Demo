package src.cli;

public class Args {
    public static String join(String[] args, int start) {
        if (args == null || args.length <= start) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < args.length; i++) {
            if (i > start) sb.append(' ');
            sb.append(args[i]);
        }
        return sb.toString();
    }

    /** Nullable parse: returns Integer or null on failure. */
    public static Integer tryParseInt(String s) {
        try { return Integer.valueOf(s); }
        catch (Exception e) { return null; }
    }
}
