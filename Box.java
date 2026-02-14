public class Box {

    private double length;
    private double height;
    private double width;

    public void setLength(double l){
        length = l;
    }

    public void setWidth(double w){
        width = w;
    }

    public void setHeight(double h){
        height = h;
    }

    public double getVolume(){
        return length * width * height;
    }
}
