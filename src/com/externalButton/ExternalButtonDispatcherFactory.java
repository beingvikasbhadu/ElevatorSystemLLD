package com.externalButton;

public class ExternalButtonDispatcherFactory {

    public static ExternalButtonDispatcher getInstance(String input)
    {
        switch(input)
        {
            case "oddEven":
//                System.out.println("hh");
                return OddEvenExternalButtonDispatcher.getInstance();
            default:
                return null;
        }
    }
}
