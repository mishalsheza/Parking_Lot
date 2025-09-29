package vehicle;

import lot.SpotType;

public class EV extends Vehicle {
    public boolean requiresPlug;
    public EV(String license, boolean requiresPlug){ 
        super(license); 
        this.requiresPlug = requiresPlug; 
    }
    @Override
    public SpotType getRequiredSpotType(){ return SpotType.EV; }
}