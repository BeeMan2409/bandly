package org.example;

public class textFormatting {
    // ANSI коды
    // Сброс
    public static final String RESET = "\u001B[0m";

    // Обычные цвета
    public static final String BLACK = "\u001B[30m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // Яркие цвета
    public static final String BRIGHT_BLACK = "\u001B[90m";
    public static final String BRIGHT_RED = "\u001B[91m";
    public static final String BRIGHT_GREEN = "\u001B[92m";
    public static final String BRIGHT_YELLOW = "\u001B[93m";
    public static final String BRIGHT_BLUE = "\u001B[94m";
    public static final String BRIGHT_PURPLE = "\u001B[95m";
    public static final String BRIGHT_CYAN = "\u001B[96m";
    public static final String BRIGHT_WHITE = "\u001B[97m";

    // Фоновые цвета
    public static final String BG_BLACK = "\u001B[40m";
    public static final String BG_RED = "\u001B[41m";
    public static final String BG_GREEN = "\u001B[42m";
    public static final String BG_YELLOW = "\u001B[43m";
    public static final String BG_BLUE = "\u001B[44m";
    public static final String BG_PURPLE = "\u001B[45m";
    public static final String BG_CYAN = "\u001B[46m";
    public static final String BG_WHITE = "\u001B[47m";

    // Стили текста
    public static final String BOLD = "\u001B[1m";
    public static final String UNDERLINE = "\u001B[4m";
    public static final String BLINK = "\u001B[5m";      // мигание (работает не везде)
    public static final String REVERSE = "\u001B[7m";     // инвертировать цвета

    // Статические методы для вывода

    // ========== ОСНОВНЫЕ ЦВЕТА ==========

    public static void red(String text) {
        System.out.print(RED + text + RESET);
    }

    public static void redln(String text) {
        System.out.print(RED + text + RESET);
    }

    public static void yellow(String text) {
        System.out.print(YELLOW + text + RESET);
    }

    public static void yellowln(String text) {
        System.out.print(YELLOW + text + RESET);
    }

    public static void blue(String text) {
        System.out.print(BLUE + text + RESET);
    }

    public static void blueln(String text) {
        System.out.print(BLUE + text + RESET);
    }

    public static void green(String text) {
        System.out.print(GREEN + text + RESET);
    }

    public static void greenln(String text) {
        System.out.print(GREEN + text + RESET);
    }

    public static void purple(String text) {
        System.out.print(PURPLE + text + RESET);
    }

    public static void purpleln(String text) {
        System.out.print(PURPLE + text + RESET);
    }

    public static void cyan(String text) {
        System.out.print(CYAN + text + RESET);
    }

    public static void cyanln(String text) {
        System.out.print(CYAN + text + RESET);
    }

    public static void white(String text) {
        System.out.print(WHITE + text + RESET);
    }

    public static void whiteln(String text) {
        System.out.print(WHITE + text + RESET);
    }

    public static void black(String text) {
        System.out.print(BLACK + text + RESET);
    }

    public static void blackln(String text) {
        System.out.print(BLACK + text + RESET);
    }

    // ========== ЯРКИЕ ЦВЕТА ==========

    public static void brightRed(String text) {
        System.out.print(BRIGHT_RED + text + RESET);
    }

    public static void brightRedln(String text) {
        System.out.print(BRIGHT_RED + text + RESET);
    }

    public static void brightGreen(String text) {
        System.out.print(BRIGHT_GREEN + text + RESET);
    }

    public static void brightGreenln(String text) {
        System.out.print(BRIGHT_GREEN + text + RESET);
    }

    public static void brightBlue(String text) {
        System.out.print(BRIGHT_BLUE + text + RESET);
    }

    public static void brightBlueln(String text) {
        System.out.print(BRIGHT_BLUE + text + RESET);
    }

    public static void brightYellow(String text) {
        System.out.print(BRIGHT_YELLOW + text + RESET);
    }

    public static void brightYellowln(String text) {
        System.out.print(BRIGHT_YELLOW + text + RESET);
    }

    // ========== ФОНОВЫЕ ЦВЕТА ==========

    public static void bgRed(String text) {
        System.out.print(BG_RED + text + RESET);
    }

    public static void bgGreen(String text) {
        System.out.print(BG_GREEN + text + RESET);
    }

    public static void bgBlue(String text) {
        System.out.print(BG_BLUE + text + RESET);
    }

    public static void bgYellow(String text) {
        System.out.print(BG_YELLOW + text + RESET);
    }

    // ========== СТИЛИ ==========

    public static void bold(String text) {
        System.out.print(BOLD + text + RESET);
    }

    public static void underline(String text) {
        System.out.print(UNDERLINE + text + RESET);
    }

    // ========== КОМБИНАЦИИ ==========

    public static void boldRed(String text) {
        System.out.print(BOLD + RED + text + RESET);
    }

    public static void boldGreen(String text) {
        System.out.print(BOLD + GREEN + text + RESET);
    }

    public static void boldYellow(String text) {
        System.out.print(BOLD + YELLOW + text + RESET);
    }

    public static void error(String text) {
        System.out.print(BOLD + BRIGHT_RED + text + RESET);
    }

    public static void success(String text) {
        System.out.print(BOLD + BRIGHT_GREEN + text + RESET);
    }

    public static void warning(String text) {
        System.out.print(BOLD + BRIGHT_YELLOW + text + RESET);
    }

    public static void info(String text) {
        System.out.print(BRIGHT_CYAN + text + RESET);
    }

    // ========== УНИВЕРСАЛЬНЫЙ МЕТОД ==========

    public static String format(String text, String color) {
        String form = (color + text + RESET);
        return form;
    }

    public static void print(String text, String color) {
        System.out.print(color + text + RESET);
    }

    public static void println(String text, String color) {
        System.out.println(color + text + RESET);
    }
}
