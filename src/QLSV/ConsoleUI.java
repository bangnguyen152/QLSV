package QLSV;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public final class ConsoleUI {
    public static final Scanner SCANNER = new Scanner(System.in, StandardCharsets.UTF_8);

    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";
    public static final String DIM = "\u001B[2m";

    private ConsoleUI() {
    }

    public static void printHeader(String title) {
        String line = "=".repeat(64);
        System.out.println();
        System.out.println(CYAN + BOLD + line + RESET);
        System.out.printf(CYAN + BOLD + "  %-60s  %n" + RESET, title);
        System.out.println(CYAN + BOLD + line + RESET);
    }

    public static void printSection(String title) {
        System.out.println("\n" + YELLOW + BOLD + ">> " + title + RESET);
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + "[OK] " + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(YELLOW + "[!] " + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + "[LOI] " + message + RESET);
    }

    public static void printDivider(int width) {
        System.out.println(DIM + "-".repeat(width) + RESET);
    }

    public static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    public static String readNonEmpty(String prompt) {
        while (true) {
            String value = readLine(prompt);
            if (!value.isEmpty()) {
                return value;
            }
            printWarning("Không được để trống, vui lòng nhập lại.");
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            String raw = readLine(prompt);
            try {
                int value = Integer.parseInt(raw);
                if (value < min || value > max) {
                    printWarning("Vui lòng nhập số trong khoảng [" + min + " - " + max + "].");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                printWarning("Giá trị không hợp lệ. Vui lòng nhập số nguyên.");
            }
        }
    }

    public static float readFloat(String prompt, float min, float max) {
        while (true) {
            String raw = readLine(prompt).replace(',', '.');
            try {
                float value = Float.parseFloat(raw);
                if (value < min || value > max) {
                    printWarning(String.format("Vui lòng nhập số trong khoảng [%.1f - %.1f].", min, max));
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                printWarning("Giá trị không hợp lệ. Vui lòng nhập số thực (VD: 8.5).");
            }
        }
    }

    public static void pause() {
        System.out.print(DIM + "\nNhấn Enter để quay lại menu..." + RESET);
        SCANNER.nextLine();
    }
}
