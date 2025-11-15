import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
class MonsterTask {
    private Scanner scanner;
    private Random random;

    public MonsterTask(Scanner scanner, Random random) {
        this.scanner = scanner;
        this.random = random;
    }

    // Главный метод, который задает вопрос
    public boolean askQuestion(Monster monster, int difficultyLevel) {
        if (monster.getType() == Monster.Type.SMALL) {
            return askSmallQuestion();
        } else {
            return askBigQuestion(difficultyLevel);
        }
    }

    // Задание для маленького монстра (простое сложение)
    private boolean askSmallQuestion() {
        int a = random.nextInt(10) + 1; // 1-10
        int b = random.nextInt(10) + 1; // 1-10
        int correctAnswer = a + b;

        System.out.println("Задание маленького монстра: Сколько будет " + a + " + " + b + "?");
        return checkAnswer(correctAnswer);
    }

    // Задание для большого монстра (зависит от сложности)
    private boolean askBigQuestion(int difficultyLevel) {
        int a, b, correctAnswer;

        switch (difficultyLevel) {
            case 1: // Легкий: Сложение побольше
                a = random.nextInt(20) + 10; // 10-29
                b = random.nextInt(20) + 10; // 10-29
                correctAnswer = a + b;
                System.out.println("Задание большого монстра: Сколько будет " + a + " + " + b + "?");
                break;
            case 2: // Средний: Умножение
                a = random.nextInt(8) + 2; // 2-9
                b = random.nextInt(8) + 2; // 2-9
                correctAnswer = a * b;
                System.out.println("Задание большого монстра: Сколько будет " + a + " * " + b + "?");
                break;
            case 3: // Сложный: Деление + Сложение
                b = random.nextInt(5) + 2; // 2-6
                a = b * (random.nextInt(5) + 2); // Гарантируем целое деление
                int c = random.nextInt(10) + 1; // 1-10
                correctAnswer = (a / b) + c;
                System.out.println("Задание большого монстра: Сколько будет (" + a + " / " + b + ") + " + c + "?");
                break;
            default:
                return askSmallQuestion(); // На всякий случай
        }

        return checkAnswer(correctAnswer);
    }

    // Общий метод для проверки ответа
    private boolean checkAnswer(int correctAnswer) {
        System.out.print("Ваш ответ: ");
        int userAnswer = -1;
        try {
            userAnswer = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Это даже не число!");
            scanner.next(); // Очистка сканера
            return false;
        }

        return userAnswer == correctAnswer;
    }
}