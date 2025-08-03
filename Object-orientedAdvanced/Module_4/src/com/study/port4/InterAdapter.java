package com.study.port4;

/*适配器设计模式：一个接口中抽象方法过多，只需要使用其中一部分时，可以使用这种模式。
适配器用abstract修饰，防止其他类创建适配器的对象。如果实现类要继承其他父类，可以让适配器继承*/
public abstract class InterAdapter implements Inter{
    @Override
    public void method() {

    }
    @Override
    public void method1() {

    }
    @Override
    public void method2() {

    }
    @Override
    public void method3() {

    }
    @Override
    public void method4() {

    }
    @Override
    public void method5() {

    }
    @Override
    public void method6() {

    }
}
