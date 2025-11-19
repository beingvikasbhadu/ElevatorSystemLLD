package com.floor;

import com.dataType.Direction;

public class FloorRequest {
    private int floorId;
    private Direction direction;

    public FloorRequest(int floorId, Direction direction) {
        this.floorId = floorId;
        this.direction = direction;
    }

    public int getFloorId() { return floorId; }
    public Direction getDirection() { return direction; }

    @Override
    public String toString() {
        return "(" + floorId + ", " + direction + ")";
    }
}
