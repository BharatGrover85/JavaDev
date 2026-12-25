class Calculator{

    //add
    int add(int a, int b){
        return a+b;
    }

    //subtract
    int subtract(int a, int b){
        return a-b;
    }

    //Multiply
    int multiply(int a, int b){
        return a*b;
    }

    double divide(double a, double b){
        return a/b;
    }

}

public class Calc {
    public static void main(String[] args) {
        Calculator c1 = new Calculator();

        int r1=c1.add(10,20);
        int r2=c1.subtract(20,10);
        int r3=c1.multiply(50,2);
        double r4=c1.divide(20,3);

        System.out.println("Result 1"+r1);
        System.out.println("Result 2"+r2);
        System.out.println("Result 3"+r3);
        System.out.println("Result 4"+r4);


    }
}
