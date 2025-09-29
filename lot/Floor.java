package lot;

import java.util.*;

import vehicle.Vehicle;
import vehicle.EV;

public class Floor {
    public final int floorId;
    public final List<ParkingSpot> spots = new ArrayList<>();
    public Floor(int id){ this.floorId = id; }

    public void addSpot(ParkingSpot s){ spots.add(s); }

    public Optional<ParkingSpot> findAvailableFor(Vehicle v){
        SpotType needed = v.getRequiredSpotType();

        if(needed == SpotType.EV && v instanceof EV ev && ev.requiresPlug){
            for(ParkingSpot s: spots) 
                if(!s.occupied && s.type==SpotType.EV && s.hasPlug) 
                    return Optional.of(s);
        }
        for(ParkingSpot s: spots) 
            if(!s.occupied && s.type==needed) 
                return Optional.of(s);

        return Optional.empty();
    }
}