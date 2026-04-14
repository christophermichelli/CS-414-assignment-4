package edu.monmouth.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {

    public static void main(String[] args) {

        if (args.length < 1) {
            System.out.println("Usage: java edu.monmouth.socket.Client <server-ip>");
            System.exit(1);
        }

        String serverIP = args[0];

        try (Socket socket = new Socket(serverIP, 3000)) {

            System.out.println("Connected to server at " + serverIP + ":3000");

            InputStream   is = socket.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (UnknownHostException e) {
            System.out.println("Unknown host: " + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            System.out.println("I/O error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}