package Parking;

import Model.Car;
import Model.CarState;
import Model.ParkingVisit;
import Model.Receipt;
import bonus.TariffSchedule;
import journal.EventType;
import journal.Journal;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Parking {
    private int capacity;
    private int occupiedPlaces;
    private ArrayList<ParkingVisit> parkingVisits;
    private ArrayList<Receipt> receipts;
    private Journal journal;
    private TariffSchedule tariffSchedule;

    public Parking(int capacity) {
        this(capacity, TariffSchedule.createDefault());
    }

    public Parking(int capacity, TariffSchedule tariffSchedule) {
        this.capacity = capacity;
        this.occupiedPlaces = 0;
        this.tariffSchedule = tariffSchedule;
        receipts = new ArrayList<>();
        parkingVisits = new ArrayList<>();
        journal = new Journal();
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupiedPlaces() {
        return occupiedPlaces;
    }

    public void setOccupiedPlaces(int occupiedPlaces) {
        this.occupiedPlaces = occupiedPlaces;
    }

    public ArrayList<ParkingVisit> getParkingVisits() {
        return parkingVisits;
    }

    public void setParkingVisits(ArrayList<ParkingVisit> parkingVisits) {
        this.parkingVisits = parkingVisits;
    }

    public ArrayList<Receipt> getReceipts() {
        return receipts;
    }

    public void setReceipts(ArrayList<Receipt> receipts) {
        this.receipts = receipts;
    }

    public Journal getJournal() {
        return journal;
    }

    public void setJournal(Journal journal) {
        this.journal = journal;
    }

    public void enter(Car car, LocalDateTime time) {
        if (occupiedPlaces >= capacity) {
            return;
        }
        if (car.getState() != CarState.DRIVING) {
            return;
        }

        parkingVisits.add(new ParkingVisit(car, time));
        occupiedPlaces++;
        car.setState(CarState.PARKED);

        journal.addEntry(car.getNumber(), time, EventType.ENTRY);
    }

    public void exit(Car car, LocalDateTime time) {
        if (car.getState() != CarState.PARKED) {
            return;
        }

        for (int i = parkingVisits.size() - 1; i >= 0; i--) {
            ParkingVisit parkingVisit = parkingVisits.get(i);
            if (parkingVisit.getCar() == car && parkingVisit.getExitTime() == null) {
                parkingVisit.setExitTime(time);

                if (parkingVisit.getDuration() > 30) {
                    int amount = parkingVisit.getAmount(tariffSchedule);
                    receipts.add(new Receipt(car.getNumber(), amount, time));
                }

                occupiedPlaces--;
                car.setState(CarState.DRIVING);
                journal.addEntry(car.getNumber(), time, EventType.EXIT);
                return;
            }
        }
    }

    public void finish(LocalDateTime time) {
        for (ParkingVisit parkingVisit : parkingVisits) {
            if (parkingVisit.getExitTime() == null) {
                parkingVisit.setExitTime(time);

                if (parkingVisit.getDuration() > 30) {
                    int amount = parkingVisit.getAmount(tariffSchedule);
                    receipts.add(new Receipt(parkingVisit.getCar().getNumber(), amount, time));
                }
                parkingVisit.getCar().setState(CarState.DRIVING);
                journal.addEntry(parkingVisit.getCar().getNumber(), time, EventType.EXIT);
            }
        }
        occupiedPlaces = 0;
    }
}