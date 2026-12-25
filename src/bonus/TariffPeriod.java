package bonus;

import java.time.LocalTime;

public class TariffPeriod {
    private LocalTime startTime;
    private LocalTime endTime;
    private int pricePerMinute;

    public TariffPeriod(LocalTime startTime, LocalTime endTime, int pricePerMinute) {
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Время не может быть пустым");
        }
        if (pricePerMinute < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной");
        }
        if (startTime.equals(endTime)) {
            throw new IllegalArgumentException("Начало и конец не могут совпадать");
        }

        this.startTime = startTime;
        this.endTime = endTime;
        this.pricePerMinute = pricePerMinute;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public int getPricePerMinute() {
        return pricePerMinute;
    }

    public void setPricePerMinute(int pricePerMinute) {
        this.pricePerMinute = pricePerMinute;
    }

    public boolean contains(LocalTime time) {
        if (startTime.isBefore(endTime)) {
            return !time.isBefore(startTime) && time.isBefore(endTime);
        }

        return !time.isBefore(startTime) || time.isBefore(endTime);
    }
}
