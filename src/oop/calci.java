package oop;

class calculator {
    int product(int a, int b){
        return a*b;
    }
    int product(int a, int b, int c){
        return a*b*c;
    }
    double product(double a, double b){
        return a*b;
    }
}

public class calci{
    public static void main(String[] args){
        calculator c= new calculator();
        System.out.println("product");
        System.out.println (c.product(1,2));
        System.out.println(c.product(1,2,3));
        System.out.println(c.product(1.5,2.6));
    }
}