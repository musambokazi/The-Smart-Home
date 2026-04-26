package com.musa.SmartHome;

public class ModernHome extends SmartHome{
    @Override
    public void enterRoom(){
        super.enterRoom();
        System.out.println("Playing Welcoming Music");
    }
}
