package com.elevatorCar;

import com.dataType.Direction;
import com.dataType.Status;
import com.display.Display;
import com.floor.FloorRequest;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class ElevatorController {
    private ElevatorCar elevatorCar;
    private PriorityQueue<FloorRequest> minHeap = new PriorityQueue<>(Comparator.comparingInt(FloorRequest::getFloorId));
    private PriorityQueue<FloorRequest> maxHeap = new PriorityQueue<>(Comparator.comparingInt(FloorRequest::getFloorId).reversed());
    private Queue<Integer> queue = new ArrayDeque<>();

    public ElevatorController(ElevatorCar elevatorCar)
    {
        this.elevatorCar=elevatorCar;
    }

   public void receiveNewRequest(Integer floorId, Direction direction)
    {
      Display display =elevatorCar.getDisplay();
      Integer currentFloorId=display.getFloorId();
      Direction currentDirection=display.getDirection();
//        System.out.println("currentFloorId:"+currentFloorId+"     currentDirectoin:"+currentDirection);
//   System.out.println("floorId:"+floorId);
        if(currentDirection== Direction.NONE)
      {
          if(floorId<=currentFloorId)
          {   display.setDirection(Direction.DOWN);
              maxHeap.add(new FloorRequest(floorId,Direction.DOWN));
          }
          else {
              display.setDirection(Direction.UP);
              minHeap.add(new FloorRequest(floorId, Direction.UP));
          }
      }
      else {
          if(currentDirection==Direction.UP)
          {

              if(currentFloorId<floorId) {
                  while (!minHeap.isEmpty() && minHeap.peek().getDirection() == Direction.DOWN && direction == Direction.UP) {
                      FloorRequest x = minHeap.poll();
                      maxHeap.add(x);
                  }
                  minHeap.add(new FloorRequest(floorId,direction));
              }
              else
                  maxHeap.add(new FloorRequest(floorId, direction));
          }
          else
          {
              if(currentFloorId>floorId) {
                  while (!maxHeap.isEmpty() && maxHeap.peek().getDirection() == Direction.UP && direction == Direction.DOWN) {
                      FloorRequest x = maxHeap.poll();
                      minHeap.add(x);
                  }
                  maxHeap.add(new FloorRequest(floorId,direction));
              }
              else
                  minHeap.add(new FloorRequest(floorId, direction));
          }
      }
    }

    public void control()
    {
        Display display=elevatorCar.getDisplay();
        Integer currentFloorId=display.getFloorId();
        Direction currentDirection=display.getDirection();
//  System.out.println("currentFloorId:"+currentFloorId+"     currentDirectoin:"+currentDirection);

        if(currentDirection==Direction.NONE)
        {
//            System.out.println("YES");
            elevatorCar.move(-1,Direction.NONE);
        }
        else
        {
            if(currentDirection==Direction.UP)
            {
//                System.out.println("minHeap.size:"+minHeap.size());
                while(!minHeap.isEmpty())
                {
                    FloorRequest floorRequest=minHeap.poll();
                    Integer floorId=floorRequest.getFloorId();
                    Direction direction=floorRequest.getDirection();
//       System.out.println("1");
                    elevatorCar.move(floorId,Direction.UP);

                }

                if(maxHeap.isEmpty())
                {
                    elevatorCar.setStatus(Status.IDEL);
                   display.setDirection(Direction.NONE);
                }
                else
                    display.setDirection(Direction.DOWN);

//                System.out.println("MaxHeapsize:"+maxHeap.size());
                while(!maxHeap.isEmpty())
                {
                    FloorRequest floorRequest=maxHeap.poll();
                    Integer floorId=floorRequest.getFloorId();
                    Direction direction=floorRequest.getDirection();
                    elevatorCar.move(floorId,Direction.DOWN);
                }

                if(minHeap.isEmpty())
                {elevatorCar.setStatus(Status.IDEL);
                    display.setDirection(Direction.NONE);
                }
                else display.setDirection(Direction.UP);
            }
            else {
                while(!maxHeap.isEmpty())
                {
                    FloorRequest floorRequest=maxHeap.poll();
                    Integer floorId=floorRequest.getFloorId();
                    Direction direction=floorRequest.getDirection();

                    elevatorCar.move(floorId,Direction.DOWN);

                }

                if(minHeap.isEmpty())
                {
                    elevatorCar.setStatus(Status.IDEL);
                    display.setDirection(Direction.NONE);
                }
                else
                    display.setDirection(Direction.UP);

                while(!minHeap.isEmpty())
                {
                    FloorRequest floorRequest=minHeap.poll();
                    Integer floorId=floorRequest.getFloorId();
                    Direction direction=floorRequest.getDirection();
                    elevatorCar.move(floorId,Direction.UP);
                }

                if(maxHeap.isEmpty()) {
                    elevatorCar.setStatus(Status.IDEL);
                    display.setDirection(Direction.NONE);
                }
                else display.setDirection(Direction.DOWN);
            }
        }

    }


    public ElevatorCar getElevatorCar() {
        return elevatorCar;
    }
}
