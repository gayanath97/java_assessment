package com.dce.clinic.notification;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
  private final NotificationStrategyFactory factory;

  public NotificationService(NotificationStrategyFactory factory) {
    this.factory = factory;
  }

  public void send(NotificationMessage message) {
    factory.get(message.getChannel()).send(message);
  }
}

