package com.jit.endTerm.Soybean;

public class SoyMilk {
    protected String condiment;

    public final void make(){
        select();
        if(hookCondiments()){
            addCondiments();
        }
        soak();
        beat();
    }

    protected void select(){
        System.out.println("第一步：选择新鲜黄豆");
    }
    protected void addCondiments(){
        System.out.println(" ");
    }
    protected void soak(){
        System.out.println(" ");
    }
    protected void beat(){
        System.out.println(" ");
    }
    protected boolean hookCondiments(){
        return true;
    }
}
