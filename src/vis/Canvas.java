package vis;

import javax.swing.*;
import java.awt.*;

public class Canvas extends JPanel {
    private String title;
    private double[] values;
    private String unit;

    public Canvas(String title, double[] values, String unit) {

        this.title = title;
        this.values = values;
        this.unit = unit;

        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int width = getWidth();
        int height = getHeight();
        int left = 55;
        int right = 20;
        int top = 45;
        int bottom = height - 40;
        int chartHeight = bottom - top;

        g.setColor(Color.BLACK);
        g.drawString(title, 20, 22);
        g.drawLine(left, top, left, bottom);
        g.drawLine(left, bottom, width - right, bottom);

        double max = 1;

        for (double value : values) {
            if (value > max) {
                max = value;
            }
        }

        int chartWidth = width - left - right;
        int barWidth = Math.max(1, chartWidth / values.length);

        for (int i = 0; i < values.length; i++) {
            int barHeight = (int) (values[i] / max * chartHeight);
            int x = left + i * barWidth;
            int y = bottom - barHeight;

            g.setColor(new Color(65, 130, 190));
            g.fillRect(x + 1, y, Math.max(1, barWidth - 2), barHeight);

            if (i % 5 == 0) {
                g.setColor(Color.BLACK);
                g.drawString(String.valueOf(i + 1), x, bottom + 17);
            }
        }

        g.setColor(Color.BLACK);
        g.drawString("Дни", width - 45, height - 8);
        g.drawString(unit, 5, top);
    }

    public static void showCharts(double[] occupied, int[] revenue, int[] under30) {
        double[] revenueValues = new double[revenue.length];
        double[] under30Values = new double[under30.length];

        for (int i = 0; i < revenue.length; i++) {
            revenueValues[i] = revenue[i] / 100.0;
            under30Values[i] = under30[i];
        }

        JFrame frame = new JFrame("Гистограммы парковки");
        frame.setLayout(new GridLayout(3, 1));
        frame.add(new Canvas("Среднее количество занятых мест", occupied, "Места"));
        frame.add(new Canvas("Ежедневный заработок ($)", revenueValues, "$"));
        frame.add(new Canvas("Машины, стоявшие меньше 30 минут", under30Values, "Машины"));
        frame.setSize(1000, 900);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
