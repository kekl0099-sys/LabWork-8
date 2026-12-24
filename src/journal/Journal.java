package journal;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Journal {
    private ArrayList<JournalEntry> entries;

    public Journal() {
        entries = new ArrayList<>();
    }

    public void addEntry(String carNumber, LocalDateTime time, EventType eventType) {
        entries.add(new JournalEntry(carNumber, time, eventType));
    }

    public ArrayList<JournalEntry> getEntries() {
        return entries;
    }

    public void printJournal() {
        for (int i = 0; i < entries.size(); i++) {
            entries.get(i).print();
        }
    }


}
