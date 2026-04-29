package test4;

public class Test {
    public static void main(String[] args) {
        // 动态初始化数组
        Commodity arr[]=new Commodity[3];
        // 创建三个商品对象
        Commodity c1=new Commodity(123456789, "华为手机01", 688, 4);
        Commodity c2=new Commodity(123879419, "华为手机02", 788, 5);
        Commodity c3=new Commodity(798456789, "华为手机03", 888, 6);
        // 商品添加到数组中
        arr[0]=c1;
        arr[1]=c2;
        arr[2]=c3;
        // 遍历
        for (int i = 0; i < arr.length; i++) {
            Commodity cs=arr[i];
            System.out.println(cs.getId()+" "+cs.getName()+" "+cs.getPrice()+" "+cs.getInventory());
        }
    }
}
