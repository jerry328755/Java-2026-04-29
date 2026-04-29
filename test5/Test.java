package test5;

public class Test {
    public static void main(String[] args) {
        int count = 0;// 记录回合数
        // 创建角色
        Role r1 = new Role("乔峰", 100);
        Role r2 = new Role("鸠摩智", 100);
        // 开始战斗
        while (true) {
            // 回合制游戏
            count++;//回合数
            r1.attack(r2);
            if (r2.getHp() == 0) {
                System.out.println(r1.getName() + "打败了" + r2.getName());
                break;
            }
            r2.attack(r1);
            if (r1.getHp() == 0) {
                System.out.println(r2.getName() + "打败了" + r1.getName());
                break;
            }
        }
        System.out.println("共计" + count + "个回合");

    }
}
