package journal;

import java.time.LocalDateTime;

public class JournalEntry {
    private String carNumber;
    private LocalDateTime time;
    private EventType type;

    public JournalEntry(String carNumber, LocalDateTime time, EventType type) {
        this.carNumber = carNumber;
        this.time = time;
        this.type = type;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public void setCarNumber(String carNumber) {
        this.carNumber = carNumber;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }

    public void print() {
        System.out.println(
                carNumber + " | " + time + " | " + type
        );
    }
}
