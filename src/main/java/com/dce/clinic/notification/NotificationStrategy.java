package com.dce.clinic.notification;

public interface NotificationStrategy {
  NotificationChannel channel();

  void send(NotificationMessage message);
}

