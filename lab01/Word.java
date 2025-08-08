public class Word {
    private final String name;
    private final int length;
    private final int x;
    private final int y;
    private final Directions direction;

    public Word(String name, int length, int x, int y, Directions direction) {
        this.name = name;
        this.length = length;
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public String getName() {
        return name;
    }

    public int getLength() {
        return length;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Directions getDirection() {
        return direction;
    }
}
