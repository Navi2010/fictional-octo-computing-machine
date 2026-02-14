public class BoxRunner {
    public static void main(String[] args){
        Box b = new Box();

        b.setLength(4);
        b.setWidth(3);
        b.setHeight(2);

        System.out.println("Volume of the box: " + b.getVolume());
    }
}
