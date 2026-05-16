public final class SquarePattern {
    private SquarePattern() {}

    public static String filled(int size, char ch) {
        StringBuilder sb = new StringBuilder();
        String line = repeat(ch, size);
        for (int i = 0; i < size; i++) {
            sb.append(line);
            if (i < size - 1) sb.append(System.lineSeparator());
        }
        return sb.toString();
    }

    public static String hollow(int size, char borderCh) {
        if (size == 1) {
            return Character.toString(borderCh);
        }

        StringBuilder sb = new StringBuilder();
        String topBottom = repeat(borderCh, size);
        sb.append(topBottom).append(System.lineSeparator());

        for (int row = 0; row < size - 2; row++) {
            sb.append(borderCh);
            sb.append(repeat(' ', size - 2));
            sb.append(borderCh).append(System.lineSeparator());
        }

        sb.append(topBottom);
        return sb.toString();
    }

    private static String repeat(char ch, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) sb.append(ch);
        return sb.toString();
    }
}

