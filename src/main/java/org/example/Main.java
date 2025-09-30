package org.example;


import javax.swing.*;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) throws Exception {
        // Start server trên cổng 2345
        ExchangeRateServer server = new ExchangeRateServer(2345);
        Thread serverThread = new Thread(server);
        serverThread.start();

        // Khởi tạo UI Swing trên luồng event
        SwingUtilities.invokeLater(() -> {
            ExchangeRateUI ui = new ExchangeRateUI();
            ui.setVisible(true);

            // Khởi động client gửi yêu cầu tới localhost
            ExchangeRateClient client = new ExchangeRateClient("127.0.0.1", 2345, data -> {
                String[] parts = data.split(Pattern.quote("|"));
                if (parts.length == 4) {
                    long time = Long.parseLong(parts[0]);
                    double tokyo = Double.parseDouble(parts[1]);
                    double newyork = Double.parseDouble(parts[2]);
                    double hongkong = Double.parseDouble(parts[3]);

                    // Cập nhật dữ liệu biểu đồ trên giao diện
                    SwingUtilities.invokeLater(() -> ui.addData(time, tokyo, newyork, hongkong));
                }
            });
            Thread clientThread = new Thread(client);
            clientThread.start();
        });
    }
}
