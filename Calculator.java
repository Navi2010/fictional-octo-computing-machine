public class Calculator {
    int a;
    int b;
}

class Add extends Calculator{
    public int add(int a, int b){

        return a+b;
    }
}

class Sub extends Calculator{
    public int sub(int a, int b){
        return a-b;
    }
}

class Mul extends Calculator{
    public int multiply(int a, int b){
        return a*b;
    }
}

class Div extends Calculator{
    public double divide(int a, int b){
        if (b==0){
            System.out.println("cannot divide by zero");
            return 0;
        }

        if (a==0){
            System.out.println("cannot divide by zero");
            return 0;
        }

        return (double) a/b;
    }
}


