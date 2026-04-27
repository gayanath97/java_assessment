package com.dce.clinic.notification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationStrategy implements NotificationStrategy {
  private static final Logger log = LoggerFactory.getLogger(SmsNotificationStrategy.class);

  @Override
  public NotificationChannel channel() {
    return NotificationChannel.SMS;
  }

  @Override
  public void send(NotificationMessage message) {
    log.info("[SMS] to={} msg={}", message.getRecipient(), message.getMessage());
  }
}

