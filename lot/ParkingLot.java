package lot;

import java.util.*;

import vehicle.*;
import bst.*;

public class ParkingLot {
    private final String name;
    private final List<Floor> floors = new ArrayList<>();
    private final TicketBST activeTickets = new TicketBST();
    private final Map<Integer, ParkingTicket> ticketMap = new HashMap<>();
    private int nextTicketId = 1000;

    // Pricing
    private final double hourlyCar = 30.0;
    private final double hourlyBike = 10.0;
    private final double hourlyVan  = 50.0;
    private final double hourlyEV   = 35.0;
    private final double evPlugPerHour = 20.0;
    private final double evBasePrice = 15.0;

    public ParkingLot(String name){ this.name = name; }
    public void addFloor(Floor f){ floors.add(f); }

    public Optional<ParkingTicket> parkVehicle(Vehicle v){
        for(Floor f: floors){
            Optional<ParkingSpot> opt = f.findAvailableFor(v);
            if(opt.isPresent()){
                ParkingSpot s = opt.get();
                s.occupied = true;
                int id = nextTicketId++;
                ParkingTicket t = new ParkingTicket(id, v, s.floorId, s.spotId);
                s.ticket = t;
                activeTickets.insert(t);
                ticketMap.put(id, t);
                System.out.println("Parked " + v + " at " + s.uid() + " ticket=" + id);
                return Optional.of(t);
            }
        }
        System.out.println("No spot available for " + v);
        return Optional.empty();
    }

    public Optional<Double> unparkVehicle(int ticketId){
        ParkingTicket t = activeTickets.search(ticketId);
        if(t == null){
            System.out.println("Ticket not found: " + ticketId);
            return Optional.empty();
        }

        ParkingSpot spot = findSpotByFloorAndId(t.floorId, t.spotId);
        if(spot == null){ return Optional.empty(); }

        t.exitTime = java.time.LocalDateTime.now();
        long minutes = t.getParkedMinutes();
        long hours = Math.max(1, (int)Math.ceil(minutes / 60.0));

        double rate = getHourlyRateFor(t.vehicle);
        double amount = hours * rate;

        if(t.vehicle instanceof EV ev && ev.requiresPlug && spot.hasPlug){
            amount += evBasePrice + (evPlugPerHour * hours);
        }

        spot.occupied = false;
        spot.ticket = null;
        activeTickets.delete(ticketId);
        ticketMap.remove(ticketId);

        System.out.printf("Unparked ticket=%d vehicle=%s duration=%d min (~%d hr) bill=₹%.2f\n",
                ticketId, t.vehicle, minutes, hours, amount);

        return Optional.of(amount);
    }

    private ParkingSpot findSpotByFloorAndId(int floorId, int spotId){
        for(Floor f: floors) if(f.floorId == floorId)
            for(ParkingSpot s: f.spots) if(s.spotId == spotId) return s;
        return null;
    }

    private double getHourlyRateFor(Vehicle v){
        if(v instanceof Bike) return hourlyBike;
        if(v instanceof Van)  return hourlyVan;
        if(v instanceof EV)   return hourlyEV;
        return hourlyCar;
    }

    public void printStatus(){
        System.out.println("Parking lot: " + name);
        for(Floor f: floors){
            System.out.println("  Floor " + f.floorId);
            for(ParkingSpot s: f.spots) System.out.println("    " + s);
        }
        System.out.println("Active tickets: " + ticketMap.keySet());
    }
}