package test4;

public class Commodity {
    // 先定义属性
    private int id;
    private String name;
    private int price;
    private int inventory;

    // 无参构造器
    public Commodity() {
    };

    // 有参构造器
    public Commodity(int id, String name, int price, int inventory) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inventory = inventory;
    }

    // get和set方法
    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        // 修复：setter方法需要接收参数
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(int price) {
        this.price = price;

    }

    public int getPrice() {
        return price;
    }

    public void setInventory(int inventory) {
        this.inventory = inventory;
    }

    public int getInventory() {
        return inventory;
    }

}
