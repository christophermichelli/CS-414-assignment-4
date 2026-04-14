package edu.monmouth.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class Server {

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(3000)) {

            System.out.println("Server is listening on port 3000...");

            Socket client = serverSocket.accept();
            System.out.println("Client connected.");

            InetAddress clientAddress = client.getInetAddress();
            String clientIP       = clientAddress.getHostAddress();
            int    clientPort     = client.getPort();
            int    localPort      = client.getLocalPort();

            System.out.println("Client IP:          " + clientIP);
            System.out.println("Client remote port: " + clientPort);
            System.out.println("Server local port:  " + localPort);

            String ntpMessage = "";
            try (Socket ntpSocket = new Socket("time.nist.gov", 13)) {

                InputStream ntpInputStream = ntpSocket.getInputStream();
                BufferedReader ntpReader =
                        new BufferedReader(new InputStreamReader(ntpInputStream));

                StringBuilder sb = new StringBuilder();
                String line;
                while ((line = ntpReader.readLine()) != null) {
                    sb.append(line).append(" ");
                }
                ntpMessage = sb.toString().trim();
                System.out.println("NTP message: " + ntpMessage);

            } catch (UnknownHostException e) {
                System.out.println("Cannot reach NTP server: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("NTP socket error: " + e.getMessage());
            }

            OutputStream os     = client.getOutputStream();
            PrintWriter  writer = new PrintWriter(os, true);

            String message = "Hi this is Chris pleased to meet you! "
                    + "I see you are coming from "
                    + clientIP
                    + " using your remote port "
                    + clientPort
                    + " accessing my port "
                    + localPort
                    + " "
                    + ntpMessage;

            writer.println(message);
            System.out.println("Message sent to client: " + message);

            client.close();

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}