package Model;

import bonus.TariffSchedule;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ParkingVisit {
    private Car car;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;

    public ParkingVisit(Car car, LocalDateTime entryTime) {
        this.car = car;
        this.entryTime = entryTime;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public void setExitTime(LocalDateTime exitTime) {
        this.exitTime = exitTime;
    }

    public long getPaidMinutes() {
        if(exitTime == null){
            return 0;
        }

        long minutes = 0;
        LocalDateTime time = entryTime;

        while (time.isBefore(exitTime)) {
            if(time.getHour() >= 9 &&  time.getHour() < 21){
                minutes += 5;
            }

            time = time.plusMinutes(5);
        }

        return minutes;
    }

    public long getDuration() {
        if (exitTime == null) {
            return 0;
        }

        return ChronoUnit.MINUTES.between(entryTime, exitTime);
    }

    public int getAmount(TariffSchedule tariffSchedule) {
        if (exitTime == null || getDuration() <= 30) {
            return 0;
        }

        return tariffSchedule.calculateAmount(entryTime, exitTime);
    }
}
