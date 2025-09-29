package vehicle;

import lot.SpotType;

public class Bike extends Vehicle {
    public Bike(String license){ super(license); }
    @Override
    public SpotType getRequiredSpotType(){ return SpotType.BIKE; }
}