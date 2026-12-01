package com.nrmyw.hud_data_event.app;

public interface OrderFoodAiEvent {

    //进入休眠，准备广告
    public void sleep();

    //开始，唤醒了
    public void start();

    //就餐人数
    public void getFoodNumb(int numb);


    //菜品忌口
    public void foodProhibition(String... prohibitionS);

    //菜单备注
    public void foodNote(String... notes);


    //呼叫服务员
    public void callWaiter();

    //开始点菜
    public void orderStart();

    //使用菜品号点餐
    public void orderFood(int foodNumb,String foodNote);

    //使用菜品点餐
    public void orderFood(String foodName,String foodNote);


    //菜品介绍
    public void foodIntroduce(String foodName);


    //结账
    public void payTheBill();

    //第三方事件,停车，发票等事件统一配置
    public void otherSystemEvent(String eventName,String... eventNote);

    //删除购物车食品
    public void deleteFood(String foodName);

    //修改购物车食品
    public void updateFood(String foodName);

    //下单制作
    public void placeAnOrder();

    //显示购物车内容
    public void showBuyCar();
}
