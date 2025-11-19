import com.buildingElevator.BuildingElevatorSystem;
import com.bulidings.Building;
import com.dataType.Direction;
import com.elevatorCar.ElevatorCar;
import com.floor.Floor;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BuildingElevatorSystem buildingElevatorSystem=new BuildingElevatorSystem();

        ElevatorCar elevatorCar1=buildingElevatorSystem.getElevatorCar1();
        ElevatorCar elevatorCar2=buildingElevatorSystem.getElevatorCar2();

        buildingElevatorSystem.pressExternalButton(elevatorCar1,5, Direction.UP);
        buildingElevatorSystem.pressInternalButton(elevatorCar1,8);
        buildingElevatorSystem.pressInternalButton(elevatorCar1,7);
        buildingElevatorSystem.startElevator(elevatorCar1);
        buildingElevatorSystem.pressExternalButton(elevatorCar1,1,Direction.UP);
        buildingElevatorSystem.startElevator(elevatorCar1);
        buildingElevatorSystem.pressInternalButton(elevatorCar1,3);
        buildingElevatorSystem.startElevator(elevatorCar1);
    }
}