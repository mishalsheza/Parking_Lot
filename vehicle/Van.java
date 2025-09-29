package vehicle;

import lot.SpotType;

public class Van extends Vehicle {
    public Van(String license){ super(license); }
    @Override
    public SpotType getRequiredSpotType(){ return SpotType.VAN; }
}