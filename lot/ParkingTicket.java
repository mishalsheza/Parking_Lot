package lot;

import java.time.*;

import vehicle.Vehicle;

public class ParkingTicket {
    public final int ticketId;
    public final Vehicle vehicle;
    public final int floorId;
    public final int spotId;
    public final LocalDateTime entryTime;
    public LocalDateTime exitTime = null;

    public ParkingTicket(int ticketId, Vehicle vehicle, int floorId, int spotId){
        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.floorId = floorId;
        this.spotId = spotId;
        this.entryTime = LocalDateTime.now();
    }

    public long getParkedMinutes(){
        LocalDateTime end = exitTime == null ? LocalDateTime.now() : exitTime;
        return Duration.between(entryTime, end).toMinutes();
    }
}