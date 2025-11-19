package com.externalButton;

import com.dataType.Direction;
import com.elevatorCar.ElevatorController;

import java.util.ArrayList;
import java.util.List;

public abstract  class ExternalButtonDispatcher {
  protected List<ElevatorController> elevatorControllers=new ArrayList<>();

  public void addElevatorController(ElevatorController elevatorController)
  {
    elevatorControllers.add(elevatorController);
  }
  public abstract void submitNewRequest(Integer floorId, Direction direction);
}
