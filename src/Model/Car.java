package Model;

public class Car {
    private String number;
    private CarState state;

    public Car(String number) {
        this.number = number;
        this.state = CarState.DRIVING;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public CarState getState() {
        return state;
    }

    public void setState(CarState state) {
        this.state = state;
    }
}
