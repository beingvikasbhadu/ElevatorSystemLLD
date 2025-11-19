package com.elevatorCar;

import com.display.Display;
import com.dataType.*;
import com.door.Door;
import com.internalButtons.InternalButtons;
import com.internalButtons.InternalButtons;

public class ElevatorCar {
    private Integer id;
    private Display display;
    InternalButtons internalButtons;
    private Status status;
    private ElevatorController elevatorController;
    private Door door;


    public ElevatorCar(Integer id, Integer initialFloorId) {
        this.id = id;
        this.status = Status.IDEL;
        this.display = new Display(initialFloorId);
        this.elevatorController = new ElevatorController(this);
        this.internalButtons = new InternalButtons(this.elevatorController);
        this.door = new Door();
    }

    public Integer getLiftId() {
        return id;
    }

    public void move(Integer floorId, Direction dir) {
        door.open();
//        System.out.println("floorId:"+floorId+"     dir:"+dir);
        if (dir != Direction.NONE && floorId != display.getFloorId()) {
            if (this.status == Status.IDEL) this.status = Status.MOVING;
            this.display.setFloorId(floorId);
            this.display.setDirection(dir);
        }
        System.out.println(this);

        door.close();
    }

    public void setStatus(Status status)
    {
        this.status=status;
    }
     public Display getDisplay()
     {
         return this.display;
     }
     public Integer getElevatorId()
     {
         return this.id;
     }

    public InternalButtons getInternalButtons() {
        return internalButtons;
    }

    public ElevatorController getElevatorController() {
        return elevatorController;
    }

    @Override
    public String toString()
    {
        return "Lift-"+this.id+", Status:"+this.status+", floor Number:"+this.display.getFloorId()+ ", Direction:"+(this.display.getDirection()== Direction.UP ? "UP":"DOWN");
    }

}
