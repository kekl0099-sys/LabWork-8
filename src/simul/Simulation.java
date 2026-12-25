package simul;

import Model.Car;
import Model.CarState;
import Parking.Parking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;

public class Simulation {
    private ArrayList<Car> cars;
    private Parking parking;
    private Random rnd;
    private LocalDateTime startTime;
    private int days;
    private long[] occupiedSum;
    private int[] steps;

    public Simulation(int carCount, int capacity, int days, LocalDateTime startTime) {
        this.days = days;
        this.startTime = startTime;
        parking = new Parking(capacity);
        cars = new ArrayList<>();
        rnd = new Random();
        occupiedSum = new long[days];
        steps = new int[days];

        for (int i = 1; i <= carCount; i++) {
            String number = String.format("CAR-%03d", i);
            cars.add(new Car(number));
        }
    }

    public void run(){
        LocalDateTime time = startTime;
        for(int day =0; day<days; day++){
            for(int steep = 0; steep <= 288; steep++){
                for(int i = 0; i < cars.size(); i++){
                    Car car = cars.get(i);
                    int chance = rnd.nextInt(100);
                    if(chance < 3){
                        if (car.getState() == CarState.DRIVING){
                            parking.enter(car, time);
                        } else {
                            parking.exit(car, time);
                        }
                    }
                }

                occupiedSum[day] += parking.getOccupiedPlaces();
                steps[day]++;
                time = time.plusMinutes(5);
            }

            parking.finish(time, car);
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

    public long[] getOccupiedSum() {
        return occupiedSum;
    }

    public void setOccupiedSum(long[] occupiedSum) {
        this.occupiedSum = occupiedSum;
    }

    public int[] getSteps() {
        return steps;
    }

    public void setSteps(int[] steps) {
        this.steps = steps;
    }
}
