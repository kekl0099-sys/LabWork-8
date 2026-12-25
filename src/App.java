import bonus.TariffSchedule;
import simul.Simulation;
import statistics.Statistis;
import vis.Canvas;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class App {
    public void start() {
        Scanner sc = new Scanner(System.in);
        int carCount = 200;
        int capacity = 20;
        int days = 30;

        System.out.println("================================");
        System.out.println("       СИМУЛЯТОР ПАРКОВКИ");
        System.out.println("================================");
        System.out.println("\nНастройка тарифов");
        TariffSchedule tariffSchedule = new TariffSchedule();

        try {
            System.out.print("Введите количество тарифных диапазонов: ");
            int count = Integer.parseInt(sc.nextLine());

            if (count < 1) {
                System.out.println("Количество диапазонов должно быть больше 0.");
                return;
            }

            for (int i = 1; i <= count; i++) {
                System.out.println("\nТариф №" + i);
                System.out.print("Время начала (HH:mm): ");
                String start = sc.nextLine();
                System.out.print("Время окончания (HH:mm): ");
                String end = sc.nextLine();
                System.out.print("Цена за минуту в центах: ");
                int price = Integer.parseInt(sc.nextLine());
                tariffSchedule.addPeriod(start, end, price);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка настройки тарифов: " + e.getMessage());
            return;
        }

        Simulation simulation = new Simulation(carCount, capacity, days, LocalDate.now().atStartOfDay(), tariffSchedule);

        System.out.println("\nМашин: " + carCount);
        System.out.println("Парковочных мест: " + capacity);
        System.out.println("Дней: " + days);

        System.out.println("\nЗапуск симуляции...");
        simulation.run();
        System.out.println("Симуляция завершена!");

        Statistis statistics = new Statistis(simulation);

        int choice = -1;
        while (choice != 0) {
            System.out.println("\n========== МЕНЮ ==========");

            System.out.println("1. Заработок за конкретный день");
            System.out.println("2. Минимальный, средний и максимальный заработок");
            System.out.println("3. ТОП-10 машин по времени на парковке");
            System.out.println("4. Количество машин меньше 30 минут за день");
            System.out.println("5. Средняя загруженность по дням");
            System.out.println("6. Машины за определенный день");
            System.out.println("7. Машины за определенный час");
            System.out.println("8. История машины по номеру");
            System.out.println("9. Все чеки");
            System.out.println("10. Весь журнал");
            System.out.println("11. Журнал за определенный день");
            System.out.println("12. Показать три гистограммы");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Номер дня (1-" + days + "): ");
                        statistics.showDay(Integer.parseInt(sc.nextLine()));
                        break;
                    case 2:
                        statistics.showRevenueStats();
                        break;
                    case 3:
                        statistics.showTop10Cars();
                        break;
                    case 4:
                        System.out.print("Номер дня (1-" + days + "): ");
                        statistics.showCarUnder30(Integer.parseInt(sc.nextLine()));
                        break;

                    case 5:
                        statistics.showAvgOccupied();
                        break;
                    case 6:
                        System.out.print("Дата (гггг-мм-дд): ");
                        statistics.showCarsByDay(LocalDate.parse(sc.nextLine()));
                        break;
                    case 7:
                        System.out.print("Дата (гггг-мм-дд): ");
                        LocalDate date = LocalDate.parse(sc.nextLine());

                        System.out.print("Час (0-23): ");
                        int hour = Integer.parseInt(sc.nextLine());

                        statistics.showCarsByHour(date, hour);
                        break;
                    case 8:
                        System.out.print("Номер машины (например CAR-001): ");
                        statistics.showCarHistory(sc.nextLine());
                        break;
                    case 9:
                        statistics.showReceipts();
                        break;
                    case 10:
                        statistics.showJournal();
                        break;
                    case 11:
                        System.out.print("Дата (гггг-мм-дд): ");
                        statistics.showJournalByDate(LocalDate.parse(sc.nextLine()));
                        break;
                    case 12:
                        Canvas.showCharts(simulation.getAverageOccupied(), simulation.getDailyRevenue(), simulation.getCarsUnder30());
                        break;
                    case 0:
                        System.out.println("Программа завершена!");
                        break;
                    default:
                        System.out.println("Такого пункта нет!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Нужно ввести число в правильном формате!");
            } catch (DateTimeParseException e) {
                System.out.println("Неправильный формат даты! Используй гггг-мм-дд.");
            }
        }

        sc.close();
    }
}