package lot;

public class ParkingSpot {
    public final int floorId;
    public final int spotId;
    public final SpotType type;
    public final boolean hasPlug; 
    public boolean occupied = false;
    public ParkingTicket ticket = null;

    public ParkingSpot(int floorId, int spotId, SpotType type, boolean hasPlug){
        this.floorId = floorId; this.spotId = spotId;
        this.type = type; this.hasPlug = hasPlug;
    }

    public String uid(){ return "F"+floorId+"S"+spotId; }

    @Override 
    public String toString(){
        return String.format("[Spot %s type=%s plug=%s occ=%s]", 
                uid(), type, hasPlug, occupied);
    }
}