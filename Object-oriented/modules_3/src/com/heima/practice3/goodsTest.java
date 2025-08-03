package com.heima.practice3;

public class goodsTest {
    public static void main(String[] args){
        Goods[] arr = new Goods[3];

        Goods g1 = new Goods("001", "手机", 5999, 100);
        Goods g2 = new Goods("002", "水杯", 200, 500);
        Goods g3 = new Goods("003", "零食", 100, 1000);

        arr[0] = g1;
        arr[1] = g2;
        arr[2] = g3;

        for (int i = 0; i < 3; i++) {
            Goods goods = arr[i];
            System.out.println(goods.getId() + "," + goods.getName() + "," + goods.getPrice() + "," + goods.getCount());
        }
    }
}
