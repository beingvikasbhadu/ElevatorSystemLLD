package com.externalButton;

import com.dataType.Direction;
import com.elevatorCar.ElevatorCar;
import com.elevatorCar.ElevatorController;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public  class OddEvenExternalButtonDispatcher extends  ExternalButtonDispatcher{

   private static OddEvenExternalButtonDispatcher instance=null;

   private OddEvenExternalButtonDispatcher(){}
   public static  OddEvenExternalButtonDispatcher getInstance()
   {
       if(instance==null) instance=new OddEvenExternalButtonDispatcher();
       return instance;
   }

    @Override
    public void submitNewRequest(Integer floorId, Direction direction) {

      for(ElevatorController elevatorController:elevatorControllers)
      {
          ElevatorCar elevatorCar=elevatorController.getElevatorCar();
          Integer elevatorId=elevatorCar.getElevatorId();
//         System.out.println("FloorId:"+floorId+" direction:"+direction);
          if(floorId%2==0 && elevatorId%2==0)
          {
              elevatorController.receiveNewRequest(floorId,direction);
          }
          else
              if(floorId%2!=0 && elevatorId%2!=0)
                  elevatorController.receiveNewRequest(floorId,direction);


      }
    }
}
