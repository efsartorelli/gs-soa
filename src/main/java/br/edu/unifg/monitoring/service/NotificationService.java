package br.edu.unifg.monitoring.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    public void notify(String message) {
        // stub: integrate external notification here
        System.out.println("Notificação enviada: " + message);
    }
}
