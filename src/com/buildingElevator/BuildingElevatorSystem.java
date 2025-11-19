package com.buildingElevator;

import com.bulidings.Building;
import com.dataType.Direction;
import com.elevatorCar.ElevatorCar;
import com.externalButton.ExternalButton;
import com.externalButton.ExternalButtonDispatcher;
import com.externalButton.OddEvenExternalButtonDispatcher;
import com.floor.Floor;

import java.util.ArrayList;
import java.util.List;

public class BuildingElevatorSystem {

    private Building building;
    private ElevatorCar elevatorCar1;
    private ElevatorCar elevatorCar2;
    private List<Floor> floors;

    public BuildingElevatorSystem()
    {
        List<Floor> floors=new ArrayList<>();
        Floor floor1=new Floor(1,"oddEven");
        Floor floor2=new Floor(2,"oddEven");
        Floor floor3=new Floor(3,"oddEven");
        Floor floor4=new Floor(4,"oddEven");
        Floor floor5=new Floor(5,"oddEven");
        Floor floor6=new Floor(6,"oddEven");
        Floor floor7=new Floor(7,"oddEven");
        Floor floor8=new Floor(8,"oddEven");
        floors.add(floor1);
        floors.add(floor2);
        floors.add(floor3);
        floors.add(floor4);
        floors.add(floor5);
        floors.add(floor6);
        floors.add(floor7);
        floors.add(floor8);
        Building building=new Building("1",floors);

        ElevatorCar elevatorCar1= new ElevatorCar(1,1);
        ElevatorCar elevatorCar2=new ElevatorCar(2,2);

        ExternalButtonDispatcher oddEvenExternalButtonDispatcher= OddEvenExternalButtonDispatcher.getInstance();
        oddEvenExternalButtonDispatcher.addElevatorController(elevatorCar1.getElevatorController());
        oddEvenExternalButtonDispatcher.addElevatorController(elevatorCar2.getElevatorController());

        this.building=building;
        this.floors=floors;
        this.elevatorCar1=elevatorCar1;
        this.elevatorCar2=elevatorCar2;
    }

   public    void  pressInternalButton(ElevatorCar elevatorCar, Integer floorId)
    {
        elevatorCar.getInternalButtons().pressButton(floorId);
    }

   public void pressExternalButton(ElevatorCar elevatorCar, Integer floorId, Direction direction){
       Floor floor= floors.get(floorId-1);
        ExternalButton externalButton=floor.getExternalButton();
        externalButton.pressButton(direction);

    }

   public  void startElevator(ElevatorCar elevatorCar)
   {
    elevatorCar.getElevatorController().control();
   }

    public Building getBuilding() {
        return building;
    }

    public ElevatorCar getElevatorCar1() {
        return elevatorCar1;
    }

    public ElevatorCar getElevatorCar2() {
        return elevatorCar2;
    }

    public List<Floor> getFloors() {
        return floors;
    }
}
