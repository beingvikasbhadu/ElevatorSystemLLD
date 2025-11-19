package com.externalButton;

import com.dataType.Direction;

public class ExternalButton {
    private Integer floorId;
    private  ExternalButtonDispatcher externalButtonDispatcher;

    public  ExternalButton(Integer floorId,String input)
    {
        this.floorId=floorId;
//        System.out.println("input:"+input);
        this.externalButtonDispatcher=ExternalButtonDispatcherFactory.getInstance(input);
    }
    public void pressButton(Direction direction)
    {
//        System.out.println("dd");
        externalButtonDispatcher.submitNewRequest(floorId,direction);
    }
}
