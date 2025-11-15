import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
class Enemies {
    private ArrayList<Monster> monsterList;
    public static final char SMALL_MONSTER_SYMBOL = 'm';
    public static final char BIG_MONSTER_SYMBOL = 'M';

    public Enemies(Map map, int difficulty, Random random) {
        this.monsterList = new ArrayList<>();

        int smallMonsterCount = 0;
        int bigMonsterCount = 0;

        // Определяем кол-во монстров по сложности
        switch (difficulty) {
            case 1: // Легкий
                smallMonsterCount = 4;
                bigMonsterCount = 1;
                break;
            case 2: // Средний
                smallMonsterCount = 3;
                bigMonsterCount = 3;
                break;
            case 3: // Сложный
                smallMonsterCount = 2;
                bigMonsterCount = 5;
                break;
        }

        // Создаем маленьких монстров
        for (int i = 0; i < smallMonsterCount; i++) {
            placeMonster(map, random, Monster.Type.SMALL);
        }
        // Создаем больших монстров
        for (int i = 0; i < bigMonsterCount; i++) {
            placeMonster(map, random, Monster.Type.BIG);
        }
    }

    // Вспомогательный метод для размещения ОДНОГО монстра
    private void placeMonster(Map map, Random random, Monster.Type type) {
        while (true) {
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());

            if (map.isCellEmpty(x, y)) {
                char symbol = (type == Monster.Type.SMALL) ? SMALL_MONSTER_SYMBOL : BIG_MONSTER_SYMBOL;
                map.setCell(x, y, symbol);
                monsterList.add(new Monster(x, y, type));
                break;
            }
        }
    }

    // Найти монстра по координатам
    public Monster getMonsterAt(int x, int y) {
        for (Monster monster : monsterList) {
            if (monster.getX() == x && monster.getY() == y) {
                return monster;
            }
        }
        return null; // Не найдено
    }

    // Удалить монстра (после победы в задании)
    public void removeMonster(Monster monster, Map map) {
        // Используем Iterator, чтобы безопасно удалить элемент из списка
        Iterator<Monster> iterator = monsterList.iterator();
        while (iterator.hasNext()) {
            Monster m = iterator.next();
            if (m == monster) {
                map.setCell(m.getX(), m.getY(), Map.EMPTY_CELL_CHAR); // Очищаем клетку
                iterator.remove(); // Удаляем из списка
                break;
            }
        }
    }
}