package ex3;

import ex3.startypes.*;

import java.util.HashMap;
import java.util.Map;


public class Flyweight {
    private Map<Character, StarType> starList;

    public Flyweight() {
        this.starList = new HashMap<>();
    }

    public void createStar(char type, int x, int y, Sky sky) {
        StarType starType = starList.get(type);
        if (starType == null) {
            switch (type) {
                case 'O':
                    starType = new OStar();
                    break;
                case 'A':
                    starType = new AStar();
                    break;
                case 'B':
                    starType = new BStar();
                    break;
                case 'F':
                    starType = new FStar();
                    break;
                case 'G':
                    starType = new GStar();
                    break;
                case 'K':
                    starType = new KStar();
                    break;
                case 'M':
                    starType = new MStar();
                    break;
            }
        }
        starList.put(type, starType);
        Star star = new Star(starType, x, y);
        sky.placeStar(star);
    }

}
