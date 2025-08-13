package com.parkinglot.parking;

import com.parkinglot.vehicle.Vehicle;

public class ParkingGarage {
  private ParkingFloor[] parkingFloors;

  public ParkingGarage(int floorCount, int spotsPerFloor) {
    this.parkingFloors = new ParkingFloor[floorCount];
    for (int i = 0; i < floorCount; i++) {
      this.parkingFloors[i] = new ParkingFloor(spotsPerFloor);
    }
  }

  public boolean parkVehicle(Vehicle vehicle) {
    for (ParkingFloor parkingFloor : this.parkingFloors) {
      if (parkingFloor.parkVehicle(vehicle)) {
        return true;
      }
    }
    return false;
  }

  public boolean removeVehicle(Vehicle vehicle) {
    for (ParkingFloor parkingFloor : parkingFloors) {
      if (parkingFloor.getVehicleSpots(vehicle) != null) {
        return true;
      }
    }
    return false;
  }

}
