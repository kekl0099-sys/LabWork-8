package vis;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class Canvas {
    private final int width;
    private final int height;
    private String[][] canvas;

    public Canvas(int width, int height) {
        this.width = width;
        this.height = height;
        canvas = new String[height][width];
        reset();
    }

    public Canvas() {
        this(80, 18);
    }

    public void drawRectangle(int x, int y, int width, int height, String symbol) {
        var toX = Math.min(x + width - 1, this.width - 1);
        var toY = Math.min(y + height - 1, this.height - 1);

        IntStream.rangeClosed(x, toX).forEach(colIndex -> {
            setPixel(colIndex, y, symbol);
            setPixel(colIndex, toY, symbol);
        });

        IntStream.rangeClosed(y, toY).forEach(rowIndex -> {
            setPixel(x, rowIndex, symbol);
            setPixel(toX, rowIndex, symbol);
        });
    }

    public void fill(String fillSymbol) {
        Arrays.stream(canvas).forEach(r -> Arrays.fill(r, fillSymbol));
    }

    public void fill() {
        fill(" ");
    }

    public void reset() {
        fill(" ");
    }

    public void setPixel(int x, int y, String symbol) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            canvas[y][x] = symbol;
        }
    }

    public void printTextLine(int x, int y, String text) {
        var maxLength = Math.min(text.length(), this.width - x);
        var symbols = text.split("");

        IntStream.range(0, Math.max(0, maxLength)).forEach(
                e -> setPixel(x + e, y, symbols[e])
        );
    }

    @Override
    public String toString() {
        return Arrays.stream(canvas).map(row -> Arrays.stream(row).collect(Collectors.joining(""))).collect(Collectors.joining("\n"));
    }

    public void drawBorder(String borderSymbol) {
        drawRectangle(0, 0, width, height, borderSymbol);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void drawHistogram(double[] values, String symbol) {
        int chartHeight = height - 4;

        double max = 1;

        for (double value : values) {
            if (value > max) {
                max = value;
            }
        }

        int barWidth = Math.max(1, (width - 4) / values.length);

        for (int i = 0; i < values.length; i++) {
            int barHeight = (int) (values[i] / max * chartHeight);
            int x = 2 + i * barWidth;

            for (int j = 0; j < barHeight; j++) {
                for (int k = 0; k < barWidth - 1; k++) {
                    setPixel(x + k, height - 3 - j, symbol);
                }
            }

            if (i % 5 == 0) {
                printTextLine(x, height - 2, String.valueOf(i + 1));
            }
        }
    }

    public static void showCharts(double[] occupied, int[] revenue, int[] under30) {
        double[] revenueValues = new double[revenue.length];
        double[] under30Values = new double[under30.length];

        for (int i = 0; i < revenue.length; i++) {
            revenueValues[i] = revenue[i] / 100.0;
            under30Values[i] = under30[i];
        }

        Canvas occupiedCanvas = new Canvas();
        occupiedCanvas.printTextLine(2, 0, "СРЕДНЕЕ КОЛИЧЕСТВО ЗАНЯТЫХ МЕСТ");
        occupiedCanvas.drawHistogram(occupied, "#");

        Canvas revenueCanvas = new Canvas();
        revenueCanvas.printTextLine(2, 0, "ЕЖЕДНЕВНЫЙ ЗАРАБОТОК ($)");
        revenueCanvas.drawHistogram(revenueValues, "*");

        Canvas under30Canvas = new Canvas();
        under30Canvas.printTextLine(2, 0, "МАШИНЫ, СТОЯВШИЕ МЕНЬШЕ 30 МИНУТ");
        under30Canvas.drawHistogram(under30Values, "+");

        System.out.println("\n==============================================");
        System.out.println(occupiedCanvas);
        System.out.println("\n==============================================");
        System.out.println(revenueCanvas);
        System.out.println("\n==============================================");
        System.out.println(under30Canvas);
        System.out.println("\n==============================================");
    }
}