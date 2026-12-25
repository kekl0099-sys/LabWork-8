package statistics;

import Model.Car;
import Model.ParkingVisit;
import Model.Receipt;
import journal.JournalEntry;
import simul.Simulation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Statistis {
    private Simulation simulation;

    public Statistis(Simulation simulation) {
        this.simulation = simulation;
    }

    public void showDay(int day) {
        if (day < 1 || day > simulation.getDays()) {
            System.out.println("Неправильный день");
            return;
        }

        int amount = simulation.getDailyRevenue()[day - 1];
        System.out.printf("Заработок за день %d: $%.2f%n", day, amount / 100.0);
    }

    public void showRevenueStats(){
        int[] revenue = simulation.getDailyRevenue();
        int min = revenue[0];
        int max = revenue[0];

        long summ = 0;
        for(int amount : revenue){
            if(amount < min){
                min = amount;
            }
            if(amount > max){
                max = amount;
            }

            summ += amount;
        }

        double avg = (double) summ / revenue.length;

        System.out.printf("Минимальный заработок: $%.2f%n", min / 100.0);
        System.out.printf("Средний заработок: $%.2f%n", avg / 100.0);
        System.out.printf("Максимальный заработок: $%.2f%n", max / 100.0);
    }

    public void showTop10Cars(){
        HashMap<String, Long> carTime = new HashMap<>();

        for(ParkingVisit visit : simulation.getParking().getParkingVisits()){
            String num = visit.getCar().getNumber();
            long duration = visit.getDuration();
            carTime.put(num, carTime.getOrDefault(num, 0L) + duration);
        }

        ArrayList<Map.Entry<String, Long>> list = new ArrayList<>(carTime.entrySet());
        list.sort((a,b) -> Long.compare(b.getValue(), a.getValue()));

        System.out.println("ТОП-10 автомобилей по общему времени:");
        for(int i  = 0; i < Math.min(10, list.size()); i++){
            System.out.println((i + 1) + ". " + list.get(i).getKey() + " | " + list.get(i).getValue() + " минут");
        }
    }

    public void showCarUnder30(int day){
        if (day < 1 || day > simulation.getDays()) {
            System.out.println("Неправильный день!");
            return;
        }

        System.out.println("Машин, стоявших меньше 30 минут: " + simulation.getCarsUnder30()[day - 1]);
    }

    public void showAvgOccupied(){
        double[] occupied = simulation.getAverageOccupied();
        int capacity = simulation.getParking().getCapacity();

        for (int i = 0; i < occupied.length; i++) {
            double percent = occupied[i] / capacity * 100;
            System.out.printf("День %d: %.2f%% (%.2f из %d мест занято)%n", i + 1, percent, occupied[i], capacity);
        }
    }

    public void showCarsByDay(LocalDate date) {
        LocalDateTime dayStart = date.atStartOfDay();
        LocalDateTime nextDay = dayStart.plusDays(1);

        boolean found = false;
        System.out.println("Машины за " + date + ":");

        for(ParkingVisit visit : simulation.getParking().getParkingVisits()){
            LocalDateTime entry = visit.getEntryTime();
            LocalDateTime exit = visit.getExitTime();

            if (entry.isBefore(nextDay) && exit.isAfter(dayStart)) {
                System.out.println(visit.getCar().getNumber());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Машин не найдено.");
        }
    }

    public void showCarsByHour(LocalDate date, int hour){
        if (hour < 0 || hour > 23) {
            System.out.println("Час должен быть от 0 до 23.");
            return;
        }

        LocalDateTime hourStart = date.atTime(hour, 0);
        LocalDateTime nextHour = hourStart.plusHours(1);
        boolean found = false;

        System.out.println("Машины " + date + " в интервале " + hour + ":00-" + (hour + 1) + ":00:");

        for (ParkingVisit visit : simulation.getParking().getParkingVisits()) {

            if (visit.getEntryTime().isBefore(nextHour) && visit.getExitTime().isAfter(hourStart)) {
                System.out.println(visit.getCar().getNumber());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Машин не найдено.");
        }
    }

    public void showCarHistory(String carNumber){
        boolean found = false;
        System.out.println("История автомобиля " + carNumber + ":");

        for(ParkingVisit visit: simulation.getParking().getParkingVisits()){
            if(visit.getCar().getNumber().equalsIgnoreCase(carNumber)){
                System.out.println("Заезд: " + visit.getEntryTime() + " | Выезд: " + visit.getExitTime() + " | Стоял: " + visit.getDuration() + " минут");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Автомобиль не найден.");
        }
    }

    public void showReceipts() {
        ArrayList<Receipt> receipts = simulation.getParking().getReceipts();

        for (Receipt receipt : receipts) {
            receipt.print();
        }
        System.out.println("Всего чеков: " + receipts.size());
    }

    public void showJournal() {
        simulation.getParking().getJournal().printJournal();
    }

    public void showJournalByDate(LocalDate date) {
        boolean found = false;

        for (JournalEntry entry : simulation.getParking().getJournal().getEntries()) {

            if (entry.getTime().toLocalDate().equals(date)) {
                entry.print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Записей за эту дату нет.");
        }
    }

}
