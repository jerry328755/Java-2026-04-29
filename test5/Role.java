package test5;

import java.util.Random;

public class Role {
    // 属性
    private String name;
    private int hp;

    // 无参构造器
    public Role() {
    }

    // 有参数构造器
    public Role(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    // 定义一个方法，用于攻击别人，谁攻击谁？
    public void attack(Role role) {
        // 计算照成的伤害
        Random r = new Random();
        int hurt = r.nextInt(20) + 1;
        // 修改下被攻击人的hp
        int remain_hp = role.getHp() - hurt;
        remain_hp = remain_hp < 0 ? 0 : remain_hp;
        role.setHp(remain_hp);

        // this表示方法的调用者
        System.out.println(this.getName() + "攻击" + role.getName() + "," + "造成了" + hurt + "点伤害," + role.getName() + "还剩下"
                + role.getHp() + "点血!");
    }
}
