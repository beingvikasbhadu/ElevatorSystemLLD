package com.bulidings;

import com.floor.Floor;

import java.util.ArrayList;
import java.util.List;

public class Building {
    private String id;
    private List<Floor> floors=new ArrayList<>();

    public Building(String id,List<Floor> floors)
    {
        this.id=id;
        this.floors=floors;
    }

    public void addFloor(Floor floor)
    {
        floors.add(floor);
    }
    public void removeFloor(Floor floor)
    {
        floors.remove(floor);
    }
}
