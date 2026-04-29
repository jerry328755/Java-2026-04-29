package test2;

public class GrilfriendTest {
    public static void main(String[] args) {
        Girlfriend gf1=new Girlfriend();
        gf1.name="Anna";
        gf1.age=18;
        gf1.gender="beautiful";
        System.out.println(gf1.name);
        System.out.println(gf1.age);
        System.out.println(gf1.gender);
        gf1.eat();
    }
}
