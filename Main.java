import lot.*;
import vehicle.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ParkingLot lot = new ParkingLot("Central Mall");

        // build 3 floors
        for(int fl=1; fl<=3; fl++){
            Floor f = new Floor(fl);
            for(int i=1;i<=5;i++) f.addSpot(new ParkingSpot(fl, i, SpotType.CAR, false));
            for(int i=6;i<=8;i++) f.addSpot(new ParkingSpot(fl, i, SpotType.BIKE, false));
            for(int i=9;i<=10;i++) f.addSpot(new ParkingSpot(fl, i, SpotType.VAN, false));
            f.addSpot(new ParkingSpot(fl, 11, SpotType.EV, true));
            f.addSpot(new ParkingSpot(fl, 12, SpotType.EV, false));
            lot.addFloor(f);
        }

        lot.printStatus();

        var t1 = lot.parkVehicle(new Car("MH01AB1234"));
        var t2 = lot.parkVehicle(new Bike("KA05XY9999"));
        var t3 = lot.parkVehicle(new EV("DL2CDE4567", true));
        var t4 = lot.parkVehicle(new Van("TN07VV0001"));
        var t5 = lot.parkVehicle(new EV("GJ11EE2222", false));

        lot.printStatus();

        System.out.println("\n...waiting 2 seconds...\n");
        Thread.sleep(2000);

        t1.ifPresent(ticket -> lot.unparkVehicle(ticket.ticketId));
        t3.ifPresent(ticket -> lot.unparkVehicle(ticket.ticketId));

        lot.printStatus();
    }
}