package org.example;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.DateAxis;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.time.Millisecond;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

public class ExchangeRateUI extends JFrame {
    private TimeSeries tokyoSeries = new TimeSeries("Tokyo");
    private TimeSeries newyorkSeries = new TimeSeries("New York");
    private TimeSeries hongkongSeries = new TimeSeries("Hong Kong");
    private JLabel statusLabel;
    private JPanel infoPanel;
    private JLabel tokyoValueLabel;
    private JLabel newyorkValueLabel;
    private JLabel hongkongValueLabel;
    private DecimalFormat df = new DecimalFormat("#,##0.00");

    public ExchangeRateUI() {
        setTitle("Exchange Rate P2P UDP - Biểu đồ realtime");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sử dụng BorderLayout cho layout chính
        setLayout(new BorderLayout(10, 10));

        // Panel header
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Tạo biểu đồ
        TimeSeriesCollection dataset = new TimeSeriesCollection();
        dataset.addSeries(tokyoSeries);
        dataset.addSeries(newyorkSeries);
        dataset.addSeries(hongkongSeries);

        JFreeChart chart = ChartFactory.createTimeSeriesChart(
                "Tỷ giá theo thời gian",
                "Thời gian",
                "Tỷ giá",
                dataset,
                true,
                true,
                false
        );

        // Tùy chỉnh biểu đồ
        customizeChart(chart);

        // Panel biểu đồ
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(800, 500));
        chartPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(chartPanel, BorderLayout.CENTER);

        // Panel thông tin
        infoPanel = createInfoPanel();
        add(infoPanel, BorderLayout.EAST);

        // Status bar
        statusLabel = new JLabel("Đang chờ dữ liệu...");
        statusLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        add(statusLabel, BorderLayout.SOUTH);
    }

    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(41, 128, 185));
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel titleLabel = new JLabel("Hệ thống theo dõi tỷ giá Exchange Rate");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("P2P UDP Real-time Monitoring");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitleLabel.setForeground(new Color(236, 240, 241));

        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);

        panel.add(textPanel, BorderLayout.WEST);

        return panel;
    }

    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 10, 10, 10),
                BorderFactory.createTitledBorder("Giá trị hiện tại")
        ));
        panel.setPreferredSize(new Dimension(220, 0));

        // Tokyo
        JPanel tokyoPanel = createMarketPanel("Tokyo", Color.RED);
        tokyoValueLabel = new JLabel("--");
        tokyoValueLabel.setFont(new Font("Arial", Font.BOLD, 16));
        tokyoPanel.add(tokyoValueLabel);

        // New York
        JPanel newyorkPanel = createMarketPanel("New York", Color.BLUE);
        newyorkValueLabel = new JLabel("--");
        newyorkValueLabel.setFont(new Font("Arial", Font.BOLD, 16));
        newyorkPanel.add(newyorkValueLabel);

        // Hong Kong
        JPanel hongkongPanel = createMarketPanel("Hong Kong", Color.ORANGE);
        hongkongValueLabel = new JLabel("--");
        hongkongValueLabel.setFont(new Font("Arial", Font.BOLD, 16));
        hongkongPanel.add(hongkongValueLabel);

        panel.add(tokyoPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(newyorkPanel);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(hongkongPanel);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createMarketPanel(String name, Color color) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 2),
                new EmptyBorder(10, 10, 10, 10)
        ));
        panel.setBackground(new Color(248, 249, 250));

        JLabel nameLabel = new JLabel(name);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setForeground(color);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(nameLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));

        return panel;
    }

    private void customizeChart(JFreeChart chart) {
        // Tùy chỉnh plot
        XYPlot plot = chart.getXYPlot();
        plot.setBackgroundPaint(Color.WHITE);
        plot.setDomainGridlinePaint(new Color(220, 220, 220));
        plot.setRangeGridlinePaint(new Color(220, 220, 220));

        // Renderer
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesPaint(0, Color.RED);
        renderer.setSeriesPaint(1, Color.BLUE);
        renderer.setSeriesPaint(2, Color.ORANGE);
        renderer.setSeriesStroke(0, new BasicStroke(2.0f));
        renderer.setSeriesStroke(1, new BasicStroke(2.0f));
        renderer.setSeriesStroke(2, new BasicStroke(2.0f));
        renderer.setDefaultShapesVisible(true);
        plot.setRenderer(renderer);

        // Định dạng trục thời gian
        DateAxis axis = (DateAxis) plot.getDomainAxis();
        axis.setDateFormatOverride(new SimpleDateFormat("HH:mm:ss"));

        // Tùy chỉnh font
        chart.getTitle().setFont(new Font("Arial", Font.BOLD, 16));
        chart.getLegend().setItemFont(new Font("Arial", Font.PLAIN, 12));
    }

    public void addData(long time, double tokyo, double newyork, double hongkong) {
        Millisecond millisecond = new Millisecond(new java.util.Date(time));
        tokyoSeries.addOrUpdate(millisecond, tokyo);
        newyorkSeries.addOrUpdate(millisecond, newyork);
        hongkongSeries.addOrUpdate(millisecond, hongkong);

        // Cập nhật giá trị hiện tại
        SwingUtilities.invokeLater(() -> {
            tokyoValueLabel.setText(df.format(tokyo));
            newyorkValueLabel.setText(df.format(newyork));
            hongkongValueLabel.setText(df.format(hongkong));

            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
            statusLabel.setText("Cập nhật lúc: " + timeFormat.format(new java.util.Date(time)));
        });
    }
}