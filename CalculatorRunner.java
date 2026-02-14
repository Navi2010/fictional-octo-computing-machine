public class CalculatorRunner {
    public static void main(String[] args){
        Add add = new Add();
        Sub sub = new Sub();
        Mul mul = new Mul();
        Div div = new Div();

        int a = 10;
        int b = 5;

        System.out.println("Add: " + add.add(a, b));
        System.out.println("Subtract: " + sub.sub(a, b));
        System.out.println("Multiply: " + mul.multiply(a, b));
        System.out.println("Division: " + div.divide(a, b));
    }
}
