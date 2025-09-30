package org.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.Random;

public class ExchangeRateServer implements Runnable {

    private DatagramSocket socket;
    private Random rand = new Random();
    private boolean running = true;

    public ExchangeRateServer(int port) throws Exception {
        socket = new DatagramSocket(port);
    }

    @Override
    public void run() {
        byte[] buf = new byte[256];
        System.out.println("ExchangeRateServer đang chạy...");
        while (running) {
            try {
                DatagramPacket packet = new DatagramPacket(buf, buf.length);
                socket.receive(packet);

                String response = generateRates();
                byte[] respBuf = response.getBytes();

                DatagramPacket responsePacket = new DatagramPacket(respBuf, respBuf.length,
                        packet.getAddress(), packet.getPort());
                socket.send(responsePacket);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        socket.close();
    }

    private String generateRates() {
        double tokyo = 100 + rand.nextDouble() * 50;
        double newyork = 110 + rand.nextDouble() * 40;
        double hongkong = 90 + rand.nextDouble() * 60;
        long timestamp = System.currentTimeMillis();
        return timestamp + "|" + tokyo + "|" + newyork + "|" + hongkong;
    }

    public void stop() {
        running = false;
    }
}
