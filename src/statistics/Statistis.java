package statistics;

import Model.ParkingVisit;
import Model.Receipt;
import simul.Simulation;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Statistis {
    private Simulation simulation;

    public Statistis(Simulation simulation) {
        this.simulation = simulation;
    }

    private LocalDateTime datStart(int day){
        return simulation.getStartTime().plusDays(day - 1);
    }

    private boolean overLaps(ParkingVisit parkingVisit, LocalDateTime start, LocalDateTime end){
        return parkingVisit.getExitTime() != null && parkingVisit.getEntryTime().isBefore(end) && parkingVisit.getExitTime().isAfter(start);
    }

    public int income(int day){
        LocalDateTime start = dayStart(day);
        LocalDateTime end = start.plusDays(1);

        ArrayList<Receipt> receipts = simulation.getParking().getReceipts();
        int summ = 0;

        for(int i = 0; i < receipts.size(); i++){
            Receipt receipt = receipts.get(i);
            LocalDateTime time = receipt.getTime();

            if(day == simulation.getDays() && time.equals(end)){
                summ +- receipt.getAmount();
            } else if(!time.isBefore(start) && time.isBefore(end)){
                summ +- receipt.getAmount();
            }
        }
        return summ;
    }

    public void incomeSummary() {
        int min = Integer.MAX_VALUE;
        int max = 0;
        int sum = 0;

        for (int day = 1; day <= simulation.getDays(); day++) {
            int value = income(day);

            if (value < min) {
                min = value;
            }
            if (value > max) {
                max = value;
            }
            sum += value;
        }

        System.out.printf("Минимум: %.2f%n", min / 100.0);
        System.out.printf("Среднее: %.2f%n", sum / 100.0 / simulation.getDays());
        System.out.printf("Максимум: %.2f%n", max / 100.0);
    }

    public void top10() {
        ArrayList<ParkingVisit> visits = simulation.getParking().getParkingVisits();
        ArrayList<String> numbers = new ArrayList<>();
        ArrayList<Long> durations = new ArrayList<>();


        for (int i = 0; i < visits.size(); i++) {
            ParkingVisit visit = visits.get(i);
            String number = visit.getCar().getNumber();

            int index = -1;

            for (int j = 0; j < numbers.size(); j++) {
                if (numbers.get(j).equals(number)) {
                    index = j;
                    break;
                }
            }

            if (index == -1) {
                numbers.add(number);
                durations.add(visit.getDuration());
            } else {
                durations.set(index, durations.get(index) + visit.getDuration());
            }
        }


        for (int i = 0; i < durations.size(); i++) {
            for (int j = i + 1; j < durations.size(); j++) {
                if (durations.get(j) > durations.get(i)) {
                    long tempTime = durations.get(i);
                    durations.set(i, durations.get(j));
                    durations.set(j, tempTime);

                    String tempNumber = numbers.get(i);
                    numbers.set(i, numbers.get(j));
                    numbers.set(j, tempNumber);
                }
            }
        }

        for (int i = 0; i < numbers.size() && i < 10; i++) {
            System.out.println((i + 1) + ". " + numbers.get(i) + " — " + durations.get(i) + " мин.");
        }
    }

    public int shortVisits(int day) {
        LocalDateTime start = dayStart(day);
        LocalDateTime end = start.plusDays(1);
        ArrayList<ParkingVisit> visits = simulation.getParking().getParkingVisits();
        ArrayList<String> numbers = new ArrayList<>();

        for (int i = 0; i < visits.size(); i++) {
            ParkingVisit visit = visits.get(i);

            if (overLaps(visit, start, end) && visit.getDuration() < 30) {
                String number = visit.getCar().getNumber();

                if (!numbers.contains(number)) {
                    numbers.add(number);
                }
            }
        }

        return numbers.size();
    }

    public double averageOccupied(int day) {
        return (double) simulation.getOccupiedSum()[day - 1] / simulation.getSteps()[day - 1];
    }

    public double occupancyPercent(int day) {
        return averageOccupied(day) * 100 / simulation.getParking().getCapacity();
    }

    public void printCars(int day, int hour) {
        LocalDateTime start = dayStart(day);
        LocalDateTime end;

        if (hour == -1) {
            end = start.plusDays(1);
        } else {
            start = start.plusHours(hour);
            end = start.plusHours(1);
        }

        ArrayList<ParkingVisit> visits = simulation.getParking().getParkingVisits();
        ArrayList<String> numbers = new ArrayList<>();

        for (int i = 0; i < visits.size(); i++) {
            ParkingVisit visit = visits.get(i);

            if (overLaps(visit, start, end)) {
                String number = visit.getCar().getNumber();

                if (!numbers.contains(number)) {
                    numbers.add(number);
                    System.out.println(number);
                }
            }
        }

        if (numbers.size() == 0) {
            System.out.println("Машин нет.");
        }
    }

    public void printCarDays(String number) {
        ArrayList<ParkingVisit> visits = simulation.getParking().getParkingVisits();
        boolean found = false;

        for (int day = 1; day <= simulation.getDays(); day++) {
            LocalDateTime start = dayStart(day);
            LocalDateTime end = start.plusDays(1);

            for (int i = 0; i < visits.size(); i++) {
                ParkingVisit visit = visits.get(i);

                if (visit.getCar().getNumber().equals(number) && overLaps(visit, start, end)) {

                    System.out.println(start.toLocalDate());
                    found = true;
                    break;
                }
            }
        }

        if (!found) {
            System.out.println("Посещений не найдено.");
        }
    }

    public double[] occupancyChart() {
        double[] values = new double[simulation.getDays()];

        for (int day = 1; day <= values.length; day++) {
            values[day - 1] = averageOccupied(day);
        }

        return values;
    }

    public double[] incomeChart() {
        double[] values = new double[simulation.getDays()];

        for (int day = 1; day <= values.length; day++) {
            values[day - 1] = income(day) / 100.0;
        }

        return values;
    }

    public double[] shortVisitsChart() {
        double[] values = new double[simulation.getDays()];

        for (int day = 1; day <= values.length; day++) {
            values[day - 1] = shortVisits(day);
        }

        return values;
    }
}
