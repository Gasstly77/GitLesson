package org.task;

public class Main {
    private static final String DELIMITER = " ";
    private static final int DELAY = 200;

    public static void main(String[] args) {
        String name = "Сергей";
        String secondName = "Жук";
        String message = name + DELIMITER + secondName;
        printWithTypingEffect(message);
    }

    private static void printWithTypingEffect(String text) {
        for (char ch : text.toCharArray()) {
            System.out.print(ch);
            try {
                Thread.sleep(Main.DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("\n[Ошибка прерывания]");
                break;
            }
        }
    }
}