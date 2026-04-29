package test;

public class Test {
    public static void main(String[] args) {
        Phone p = new Phone();
        p.brand="iphone";
        p.price=20000.0;
        System.out.println(p.brand);
        System.out.println(p.price);
        p.call();
        p.playGame();
    }
}
