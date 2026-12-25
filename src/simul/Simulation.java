package simul;

import Model.Car;
import Model.CarState;
import Model.ParkingVisit;
import Parking.Parking;
import bonus.TariffSchedule;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;

public class Simulation {
    private ArrayList<Car> cars;
    private Parking parking;
    private Random rnd;
    private LocalDateTime startTime;
    private int days;
    private double[] averageOccupied;
    private int[] dailyRevenue;
    private int[] carsUnder30;

    public Simulation(int carCount, int capacity, int days, LocalDateTime startTime) {
        this(carCount, capacity, days, startTime, TariffSchedule.createDefault());
    }

    public Simulation(int carCount, int capacity, int days, LocalDateTime startTime, TariffSchedule tariffSchedule) {
        this.days = days;
        this.startTime = startTime;
        parking = new Parking(capacity, tariffSchedule);
        cars = new ArrayList<>();
        rnd = new Random();
        averageOccupied = new double[days];
        dailyRevenue = new int[days];
        carsUnder30 = new int[days];

        for (int i = 1; i <= carCount; i++) {
            String number = String.format("CAR-%03d", i);
            cars.add(new Car(number));
        }
    }

    public void run(){
        LocalDateTime time = startTime;

        for(int day = 0; day < days; day++){
            long occupiedSum = 0;
            for(int steep = 0; steep < 288; steep++){
                int receiptsBefore = parking.getReceipts().size();
                for(Car car : cars){
                    int chance = rnd.nextInt(100);
                    if(chance < 3){
                        if (car.getState() == CarState.DRIVING){
                            parking.enter(car, time);
                        } else {
                            parking.exit(car, time);
                        }
                    }
                }

                occupiedSum += parking.getOccupiedPlaces();

                for (int i = receiptsBefore; i < parking.getReceipts().size(); i++){
                    dailyRevenue[day] += parking.getReceipts().get(i).getAmount();
                }

                for (ParkingVisit visit : parking.getParkingVisits()){
                    if(visit.getExitTime() != null && visit.getExitTime().equals(time) && visit.getDuration() < 30){
                        carsUnder30[day]++;
                    }
                }
                time = time.plusMinutes(5);
            }
            averageOccupied[day] = occupiedSum / 288.0;
        }

        int receiptsBeforeFinish = parking.getReceipts().size();
        parking.finish(time);

        for (int i = receiptsBeforeFinish; i < parking.getReceipts().size(); i++){
            dailyRevenue[days - 1] += parking.getReceipts().get(i).getAmount();
        }

        for(ParkingVisit visit : parking.getParkingVisits()){
            if(visit.getExitTime() != null && visit.getExitTime().equals(time) &&  visit.getDuration() < 30){
                carsUnder30[days - 1]++;
            }
        }
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public void setCars(ArrayList<Car> cars) {
        this.cars = cars;
    }

    public Parking getParking() {
        return parking;
    }

    public void setParking(Parking parking) {
        this.parking = parking;
    }

    public Random getRnd() {
        return rnd;
    }

    public void setRnd(Random rnd) {
        this.rnd = rnd;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public double[] getAverageOccupied() {
        return averageOccupied;
    }

    public void setAverageOccupied(double[] averageOccupied) {
        this.averageOccupied = averageOccupied;
    }

    public int[] getDailyRevenue() {
        return dailyRevenue;
    }

    public void setDailyRevenue(int[] dailyRevenue) {
        this.dailyRevenue = dailyRevenue;
    }

    public int[] getCarsUnder30() {
        return carsUnder30;
    }

    public void setCarsUnder30(int[] carsUnder30) {
        this.carsUnder30 = carsUnder30;
    }
}
