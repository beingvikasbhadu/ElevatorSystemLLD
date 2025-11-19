package com.display;

import com.dataType.Direction;

public class Display {
    Direction direction;
    Integer floorId;

    public Display(Integer initialFloorId)
    {
        this.direction=Direction.NONE;
        this.floorId=initialFloorId;
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;

//            System.out.println("No request");
    }

    public Integer getFloorId() {
        return floorId;
    }

    public void setFloorId(Integer floorId) {
        this.floorId = floorId;
    }
}
