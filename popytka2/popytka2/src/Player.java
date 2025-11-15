import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
class Player {
    private int x;
    private int y;
    private int prevX; // запоминаем прошлые координаты
    private int prevY;
    private int health;
    private static final char SYMBOL = 'H';

    public Player(Map map, Random random) {
        this.health = 3;
        this.y = map.getHeight() - 1;
        this.x = random.nextInt(map.getWidth());

        this.prevX = this.x;
        this.prevY = this.y;

        map.setCell(this.x, this.y, SYMBOL);
    }

    public void moveTo(int newX, int newY, Map map) {
        // Очищаем старую ячейку
        map.setCell(this.x, this.y, Map.EMPTY_CELL_CHAR);

        // Запоминаем старую позицию
        this.prevX = this.x;
        this.prevY = this.y;

        // Двигаемся на новую
        this.x = newX;
        this.y = newY;

        // Ставим себя на новую ячейку
        map.setCell(this.x, this.y, SYMBOL);
    }

    public void moveBack(Map map) {
        moveTo(this.prevX, this.prevY, map);
    }

    public void takeDamage(int amount) {
        this.health -= amount;
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public int getHealth() { return health; }
    public int getX() { return x; }
    public int getY() { return y; }
}