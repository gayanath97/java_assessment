package com.dce.clinic.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationStrategy implements NotificationStrategy {
  private static final Logger log = LoggerFactory.getLogger(EmailNotificationStrategy.class);

  @Override
  public NotificationChannel channel() {
    return NotificationChannel.EMAIL;
  }

  @Override
  public void send(NotificationMessage message) {
    log.info("[EMAIL] to={} msg={}", message.getRecipient(), message.getMessage());
  }
}

