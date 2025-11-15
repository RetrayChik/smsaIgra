import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.util.InputMismatchException;
class Castle {
    private int x;
    private int y;
    public static final char SYMBOL = 'C';

    public Castle(Map map, Random random) {
        this.y = 0;
        this.x = random.nextInt(map.getWidth());

        map.setCell(this.x, this.y, SYMBOL);
    }

    public int getX() { return x; }
    public int getY() { return y; }
}