
public enum Directions {
    UP("Up", new int[]{-1, 0}),
    DOWN("Down", new int[]{1, 0}),
    LEFT("Left", new int[]{0, -1}),
    RIGHT("Right", new int[]{0, 1}),
    UPLEFT("UpLeft", new int[]{-1, -1}),
    UPRIGHT("UpRight", new int[]{-1, 1}),
    DOWNLEFT("DownLeft", new int[]{1, -1}),
    DOWNRIGHT("DownRight", new int[]{1, 1});

    private final int[] direction;
    private final String name;

    Directions(String name, int[] direction) {
        this.name = name;
        this.direction = direction;
    }

    public int[] getDirection() {
        return direction;
    }

    public String getName() {
        return name;
    }
}
