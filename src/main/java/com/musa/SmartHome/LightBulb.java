package com.musa.SmartHome;

public class LightBulb {
    private boolean isOn = false;

    public void toggle(){
        isOn = !isOn;
        System.out.println("Bulb is now" + (isOn ? "ON" : "OFF"));
    }
}
