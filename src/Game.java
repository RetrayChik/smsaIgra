import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
class Game {
    private Map map;
    private Player player;
    private Castle castle;
    private Enemies enemies;
    private MonsterTask monsterTask; // Новый класс для заданий

    private int difficultyLevel;
    private Scanner scanner;
    private Random random;
    private boolean gameIsRunning;

    public Game() {
        this.scanner = new Scanner(System.in);
        this.random = new Random();
        this.gameIsRunning = true;
        this.monsterTask = new MonsterTask(scanner, random); // Инициализируем
    }

    public void start() {
        startGameMessage();
        this.difficultyLevel = selectDifficulty();

        this.map = new Map(10, 5);
        this.player = new Player(map, random);
        this.castle = new Castle(map, random);
        this.enemies = new Enemies(map, difficultyLevel, random);

        mainGameLoop();

        scanner.close();
        System.out.println("--- Конец игры ---");
    }

    private void mainGameLoop() {
        while (this.gameIsRunning) {
            map.print();
            System.out.println("Жизни Героя: " + player.getHealth());
            System.out.println("--- Ваш ход ---");

            int newX = askForCoordinate("X (горизонталь)");
            int newY = askForCoordinate("Y (вертикаль)");

            if (!isValidMove(newX, newY)) {
                System.out.println("Неверный ход! Двигаться можно только на 1 клетку.");
                continue;
            }

            // Запоминаем, что было в ячейке, ДО того как игрок туда пошел
            char cellType = map.getCell(newX, newY);

            // Игрок двигается
            player.moveTo(newX, newY, map);

            // Обрабатываем то, на что он наступил
            handleCellEncounter(cellType, newX, newY);

            if (!player.isAlive()) {
                System.out.println("\nПРОИГРЫШ! У вас закончились жизни.");
                map.print();
                this.gameIsRunning = false;
            }
        }
    }

    private int askForCoordinate(String coordName) {
        while (true) {
            System.out.print("Введите координату " + coordName + ": ");
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: Введите число.");
                scanner.next();
            }
        }
    }

    private boolean isValidMove(int newX, int newY) {
        if (!map.isWithinBounds(newX, newY)) {
            System.out.println("Ошибка: Эти координаты за пределами карты.");
            return false;
        }

        int dx = Math.abs(newX - player.getX());
        int dy = Math.abs(newY - player.getY());

        // Разрешает ход на 1 клетку (включая диагонали)
        // и запрещает стоять на месте (dx + dy > 0)
        return (dx <= 1 && dy <= 1) && (dx + dy > 0);
    }

    // Метод обновлен для обработки заданий
    private void handleCellEncounter(char cellType, int x, int y) {
        if (cellType == Castle.SYMBOL) {
            System.out.println("\nПОБЕДА! Вы достигли замка!");
            map.print();
            this.gameIsRunning = false;
        }
        else if (cellType == Enemies.SMALL_MONSTER_SYMBOL || cellType == Enemies.BIG_MONSTER_SYMBOL) {

            Monster monster = enemies.getMonsterAt(x, y);
            if (monster == null) return; // На всякий случай

            System.out.println("Вы наткнулись на монстра!");
            boolean solved = monsterTask.askQuestion(monster, difficultyLevel);

            if (solved) {
                System.out.println("Правильно! Монстр исчезает.");
                enemies.removeMonster(monster, map);
            } else {
                System.out.println("Неправильно! Вы теряете 1 жизнь.");
                player.takeDamage(1);
                // Игрок "отскакивает" на свою предыдущую позицию
                player.moveBack(map);
            }
        }
    }

    private void startGameMessage() {
        System.out.println("======================================");
        System.out.println("== Добро пожаловать в Игру 'Герой и Замок' ==");
        System.out.println("======================================");
    }

    private int selectDifficulty() {
        System.out.println("\n--- Выбор Уровня Сложности ---");
        System.out.println("1: Легкий, 2: Средний, 3: Сложный");

        while (true) {
            System.out.print("Введите номер (1, 2 или 3): ");
            try {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= 3) {
                    System.out.println("Вы выбрали: " + choice);
                    return choice;
                } else {
                    System.out.println("Ошибка: Введите число от 1 до 3.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: Введите именно число (1, 2 или 3).");
                scanner.next();
            }
        }
    }
}