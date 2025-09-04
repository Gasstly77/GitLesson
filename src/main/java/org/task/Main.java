package org.task;

public class Main {
    private static final String DELIMITER = " ";
    private static final int DELAY = 200;
    public static final String ANSI_GREEN  = "\u001B[32m";
    public static final String ANSI_RED    = "\u001B[31m";

    public static void main(String[] args) {
        String name = "Сергей";
        String secondName = "Жук";
        String message = name + DELIMITER + secondName;
        printWithTypingEffect(message);
    }

    private static void printWithTypingEffect(String text) {
        for (char ch : text.toCharArray()) {
            System.out.print(ANSI_GREEN + ch);
            try {
                Thread.sleep(Main.DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(ANSI_RED + "\n[Ошибка прерывания]");
                break;
            }
        }
    }
}