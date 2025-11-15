import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
class Monster {
    // Тип монстра
    public enum Type {
        SMALL,
        BIG
    }

    private int x;
    private int y;
    private Type type;

    public Monster(int x, int y, Type type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public Type getType() { return type; }
}