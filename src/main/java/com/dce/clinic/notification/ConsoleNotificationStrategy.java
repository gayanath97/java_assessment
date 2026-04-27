package com.dce.clinic.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ConsoleNotificationStrategy implements NotificationStrategy {
  private static final Logger log = LoggerFactory.getLogger(ConsoleNotificationStrategy.class);

  @Override
  public NotificationChannel channel() {
    return NotificationChannel.CONSOLE;
  }

  @Override
  public void send(NotificationMessage message) {
    log.info("[NOTIFICATION][{}] recipient={} msg={}", message.getChannel(), message.getRecipient(), message.getMessage());
  }
}

