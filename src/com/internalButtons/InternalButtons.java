package com.internalButtons;

import com.dataType.Direction;
import com.display.Display;
import com.elevatorCar.ElevatorCar;
import com.elevatorCar.ElevatorController;

public class InternalButtons {
    private ElevatorController elevatorController;

    public InternalButtons(ElevatorController elevatorController)
    {
        this.elevatorController=elevatorController;
    }
    // in future we can add shape of button
    public void pressButton(Integer floorId) {

        ElevatorCar elevatorCar = elevatorController.getElevatorCar();
        Integer elevatorId = elevatorCar.getElevatorId();

//        System.out.println("floorId"+floorId);
//        System.out.println("elevatorId"+elevatorId);
        if ((elevatorId % 2 == 0 && floorId % 2 == 0) ||(elevatorId % 2 != 0 && floorId % 2 != 0))
        {

            Display display = elevatorController.getElevatorCar().getDisplay();
            Integer currentFloorId = display.getFloorId();
            Direction currenDirection = display.getDirection();

            if(currenDirection==Direction.NONE)
                elevatorController.receiveNewRequest(floorId,Direction.NONE);
            else {

                if (currenDirection == Direction.UP) {
                    if (currentFloorId < floorId)
                        elevatorController.receiveNewRequest(floorId, Direction.UP);
                    else
                        elevatorController.receiveNewRequest(floorId, Direction.DOWN);

                } else {
                    if (currentFloorId > floorId)
                        elevatorController.receiveNewRequest(floorId, Direction.DOWN);
                    else
                        elevatorController.receiveNewRequest(floorId, Direction.UP);
                }
            }
        }
        else
            System.out.println("Skipped, this lift is not allowed to go "+floorId +"!");
    }

}
