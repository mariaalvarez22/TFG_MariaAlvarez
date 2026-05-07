package com.maria;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.Desktop;
import java.net.URI;

@SpringBootApplication
public class CacharelaArtesaniaApplication {

    public static void main(String[] args) {
        SpringApplication.run(CacharelaArtesaniaApplication.class, args);

        try {
            String url = "http://localhost:8080/"; 
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                System.out.println("Abre manualmente el navegador en: " + url);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}