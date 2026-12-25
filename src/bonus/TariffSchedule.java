package bonus;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public class TariffSchedule {
    private ArrayList<TariffPeriod> periods;
    public TariffSchedule() {
        periods = new ArrayList<>();
    }

    public void addPeriod(String start, String end, int pricePerMin) {
        LocalTime startTime = LocalTime.parse(start);
        LocalTime endTime = LocalTime.parse(end);
        TariffPeriod newPeriod = new TariffPeriod(startTime, endTime, pricePerMin);

        for (int min = 0; min < 24 * 60; min++) {
            LocalTime time =  LocalTime.of(min / 60, min % 60);

            if (newPeriod.contains(time)) {
                for (TariffPeriod period : periods) {
                    if (period.contains(time)) {
                        throw new IllegalArgumentException("Тарифные диапазоны пересекаются: " + time);
                    }
                }
            }
        }
        periods.add(newPeriod);
    }

    public int getPricePerMinute(LocalDateTime time) {
        for (TariffPeriod period : periods) {
            if (period.contains(time.toLocalTime())) {
                return period.getPricePerMinute();
            }
        }
        return 0;
    }

    public int calculateAmount(LocalDateTime entryTime, LocalDateTime exitTime) {
        int amount = 0;
        LocalDateTime time = entryTime;

        while (time.isBefore(exitTime)) {
            amount += getPricePerMinute(time);
            time = time.plusMinutes(1);
        }
        return amount;
    }

    public static TariffSchedule createDefault() {
        TariffSchedule schedule = new TariffSchedule();
        schedule.addPeriod("09:00", "21:00", 2);
        schedule.addPeriod("21:00", "09:00", 0);
        return schedule;
    }
}
