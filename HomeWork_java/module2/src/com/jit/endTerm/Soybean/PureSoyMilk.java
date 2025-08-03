package com.jit.endTerm.Soybean;

public class PureSoyMilk extends SoyMilk{
    @Override
    protected boolean hookCondiments(){
        return false;
    }
    @Override
    protected void soak(){
        System.out.println("第二步：黄豆开始浸泡，需要2小时");
    }
    @Override
    protected void beat(){
        System.out.println("第三步：黄豆放豆浆机中打碎");
    }

}
