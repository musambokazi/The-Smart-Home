package com.musa.SmartHome;

public class SmartHome {
    private LightBulb kitchenLight = new LightBulb();

    public void enterRoom(){
        kitchenLight.toggle();
    }
}
