package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.*;

@SpringBootApplication
public class RepairBookSpringBootApp {
    public static void main(String[] args) {

        SpringApplication.run(RepairBookSpringBootApp.class, args);

        // Автоматически открыть браузер
        try {
            String url = "http://localhost:8080";
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new java.net.URI(url));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}