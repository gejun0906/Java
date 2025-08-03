package com.jit.endTerm.Soybean;

public class PeanutSoyMilk extends SoyMilk{
    public PeanutSoyMilk(String condiment){
        this.condiment = condiment;
    }

    @Override
    protected void addCondiments(){
        System.out.println("第二步：添加" + condiment);
    }
    @Override
    protected void soak(){
        System.out.println("第三步：黄豆和" + condiment + "开始浸泡，需要3小时");
    }
    @Override
    protected void beat(){
        System.out.println("第四步：黄豆和" + condiment + "放到豆浆机中打碎");
    }

}
