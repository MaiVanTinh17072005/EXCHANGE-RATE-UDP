package org.example;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.function.Consumer;

public class ExchangeRateClient implements Runnable {

    private String serverIp;
    private int serverPort;
    private boolean running = true;
    private Consumer<String> onDataReceived;

    public ExchangeRateClient(String serverIp, int serverPort, Consumer<String> onDataReceived) {
        this.serverIp = serverIp;
        this.serverPort = serverPort;
        this.onDataReceived = onDataReceived;
    }

    @Override
    public void run() {
        try (DatagramSocket socket = new DatagramSocket()) {
            while (running) {
                byte[] buf = "REQUEST".getBytes();
                InetAddress address = InetAddress.getByName(serverIp);
                DatagramPacket packet = new DatagramPacket(buf, buf.length, address, serverPort);
                socket.send(packet);

                byte[] recvBuf = new byte[256];
                DatagramPacket responsePacket = new DatagramPacket(recvBuf, recvBuf.length);
                socket.receive(responsePacket);

                String data = new String(responsePacket.getData(), 0, responsePacket.getLength());
                if (onDataReceived != null) {
                    onDataReceived.accept(data);
                }

                Thread.sleep(1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void stop() {
        running = false;
    }
}

