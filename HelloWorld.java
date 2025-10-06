public class HelloWorld {
    private static final String RESET = "\u001B[0m";
    // Brighter color sequence for rainbow style output.
    private static final String[] COLORS = {
        "\u001B[38;5;196m", // red
        "\u001B[38;5;202m", // orange
        "\u001B[38;5;220m", // yellow
        "\u001B[38;5;46m",  // green
        "\u001B[38;5;51m",  // cyan
        "\u001B[38;5;27m",  // blue
        "\u001B[38;5;201m"  // magenta
    };

    private static final String[] BANNER = {
        " _   _      _ _         __        __         _     _ ",
        "| | | | ___| | | ___    \\ \\      / /__  _ __| | __| |",
        "| |_| |/ _ \\ | |/ _ \\    \\ \\ /\\ / / _ \\| '__| |/ _` |",
        "|  _  |  __/ | | (_) |    \\ V  V / (_) | |  | | (_| |",
        "|_| |_|\\___|_|_|\\___( )    \\_/\\_/ \\___/|_|  |_|\\__,_|",
        "                      |/                              "
    };

    private static final String MESSAGE = "Hello World";
    private static final java.util.Random RANDOM = new java.util.Random();

    public static void main(String[] args) throws InterruptedException {
        hideCursor();
        try {
            clearScreen();
            animateBanner(18);
            animateMessage();
            rainConfetti(24);
            printFinale();
        } finally {
            resetColor();
            showCursor();
        }
    }

    private static void printBanner() {
        for (String line : BANNER) {
            System.out.println(paintGradient(line));
        }
    }

    private static void animateBanner(int cycles) throws InterruptedException {
        for (int cycle = 0; cycle < cycles; cycle++) {
            System.out.print("\u001B[H");
            for (int line = 0; line < BANNER.length; line++) {
                System.out.println(paintGradient(BANNER[line], cycle + line * 2));
            }
            System.out.flush();
            Thread.sleep(80);
        }
        System.out.print("\u001B[H");
        printBanner();
    }

    private static void animateMessage() throws InterruptedException {
        System.out.println();
        System.out.println();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < MESSAGE.length(); i++) {
            builder.append(MESSAGE.charAt(i));
            String colored = paintGradient(builder.toString(), i);
            System.out.print("\r" + colored);
            System.out.flush();
            Thread.sleep(120);
        }
        System.out.println();
    }

    private static void rainConfetti(int lines) throws InterruptedException {
        for (int i = 0; i < lines; i++) {
            StringBuilder line = new StringBuilder();
            int leadingSpaces = RANDOM.nextInt(24);
            for (int s = 0; s < leadingSpaces; s++) {
                line.append(' ');
            }
            String color = COLORS[RANDOM.nextInt(COLORS.length)];
            char symbol = "*+x".charAt(RANDOM.nextInt(3));
            line.append(color).append(symbol).append(RESET);
            System.out.println(line);
            System.out.flush();
            Thread.sleep(60);
        }
    }

    private static void printFinale() {
        System.out.println();
        String date = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ISO_DATE);
        System.out.println(paintGradient(">>> " + date + " <<<", RANDOM.nextInt(100)));
    }

    private static String paintGradient(String text) {
        return paintGradient(text, 0);
    }

    private static String paintGradient(String text, int offset) {
        StringBuilder colored = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String color = COLORS[Math.floorMod(i + offset, COLORS.length)];
            colored.append(color).append(text.charAt(i));
        }
        colored.append(RESET);
        return colored.toString();
    }

    private static void clearScreen() {
        System.out.print("\u001B[2J\u001B[H");
    }

    private static void resetColor() {
        System.out.print(RESET);
    }

    private static void hideCursor() {
        System.out.print("\u001B[?25l");
    }

    private static void showCursor() {
        System.out.print("\u001B[?25h");
    }
}
