package linal;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ЗАПУСК ТЕСТОВ===");

        Tests.testVectors();
        Tests.testMatrices();
        Tests.testExceptions();

        System.out.println("\n=== ТЕСТИРОВАНИЕ ЗАВЕРШЕНО ===");
    }
}