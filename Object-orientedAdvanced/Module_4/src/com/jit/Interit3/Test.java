package com.jit.Interit3;

public class Test {
    public static void main(String[] args) {
        Manager m = new Manager("heima001", "zzw", 100, 10);
        System.out.println(m.getId() + "," + m.getName() + "," + m.getSalary() + "," + m.getBouns());
        m.eat();
        m.work();

        Cook c = new Cook();
        c.setId("heima002");
        c.setName("zc");
        c.setSalary(1.0);
        System.out.println(c.getId() + "," + c.getName() + "," + c.getSalary());
        c.eat();
        c.work();
    }
}
