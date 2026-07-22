/**
 * Task 11: Pass two Box objects to compare volume
 * Input: Box1: 3 4 5, Box2: 5 4 6
 * Expected Output: Larger Box Volume = 120
 */
public class PassTwoObjects {
    public static void main(String[] args) {
        Box b1 = new Box(3, 4, 5);
        Box b2 = new Box(5, 4, 6);
        Box.displayLargerVolume(b1, b2);
    }
}

class Box {
    int volume;
    public Box(int w, int h, int d) {
        this.volume = w * h * d;
    }
    public static void displayLargerVolume(Box box1, Box box2) {
        int maxVol = Math.max(box1.volume, box2.volume);
        System.out.println("Larger Box Volume = " + maxVol);
    }
}
