package vehicle;

import lot.SpotType;

public class Car extends Vehicle {
    public Car(String license){ super(license); }
    @Override
    public SpotType getRequiredSpotType(){ return SpotType.CAR; }
}