import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
class Map {
    private char[][] grid;
    private int width;
    private int height;

    public static final char EMPTY_CELL_CHAR = '.';

    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.grid = new char[height][width];

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                grid[y][x] = EMPTY_CELL_CHAR;
            }
        }
    }

    public void print() {
        System.out.println("\n--- Ваше Игровое Поле ---");
        // Печать координат X
        System.out.print("  "); // Сдвиг для Y
        for (int x = 0; x < width; x++) {
            System.out.print(x + " ");
        }
        System.out.println();

        for (int y = 0; y < height; y++) {
            System.out.print(y + " "); // Печать координат Y
            for (int x = 0; x < width; x++) {
                System.out.print(grid[y][x] + " ");
            }
            System.out.println();
        }
        System.out.println("--------------------------");
    }

    public void setCell(int x, int y, char symbol) {
        if (isWithinBounds(x, y)) {
            this.grid[y][x] = symbol;
        }
    }

    public char getCell(int x, int y) {
        if (isWithinBounds(x, y)) {
            return this.grid[y][x];
        }
        return ' '; // Возвращаем пробел, если вышли за границы
    }

    public boolean isCellEmpty(int x, int y) {
        if (isWithinBounds(x, y)) {
            return this.grid[y][x] == EMPTY_CELL_CHAR;
        }
        return false;
    }

    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }
}