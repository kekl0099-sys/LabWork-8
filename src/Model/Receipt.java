package Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Receipt {
    private String carNumber;
    private int amount;
    private LocalDateTime time;

    public Receipt(String carNumber, int amount, LocalDateTime time) {
        this.carNumber = carNumber;
        this.amount = amount;
        this.time = time;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public void print() {
        System.out.printf(
                "%s | %s | %.2f%n",
                carNumber, time, amount / 100.0
        );
    }
}
