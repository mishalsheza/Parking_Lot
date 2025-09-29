package vehicle;

import lot.SpotType;

public abstract class Vehicle {
    protected final String license;
    public Vehicle(String license) { this.license = license; }
    public abstract SpotType getRequiredSpotType();
    @Override
    public String toString() { return getClass().getSimpleName() + "(" + license + ")"; }
}