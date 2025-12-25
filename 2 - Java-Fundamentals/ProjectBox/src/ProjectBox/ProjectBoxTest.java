package ProjectBox;

public class ProjectBoxTest {

    public static void main(String[] args) {
        Box firstBox = new Box();
        firstBox.height = 2;
        firstBox.width = 3;
        firstBox.depth = 6;
        System.out.println("Volume of the first box = " + firstBox.calculateVolume());
        
        Box secondBox = new Box(2, 3, 6);
        System.out.println("Volume of the second Box = " + secondBox.calculateVolume());
    }
}
