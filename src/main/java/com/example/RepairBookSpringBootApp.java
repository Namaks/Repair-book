package com.example;

import java.awt.Desktop;
import java.net.URI;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RepairBookSpringBootApp {
    public RepairBookSpringBootApp() {
    }

    public static void main(String[] args) {
        SpringApplication.run(RepairBookSpringBootApp.class, args);

        try {
            String url = "http://localhost:8080";
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            }
        } catch (Exception var2) {
            var2.printStackTrace();
        }

    }
}
