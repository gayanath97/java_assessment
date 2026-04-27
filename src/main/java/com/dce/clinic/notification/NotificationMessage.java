package com.dce.clinic.notification;

public class NotificationMessage {
  private final NotificationChannel channel;
  private final String recipient;
  private final String message;

  public NotificationMessage(NotificationChannel channel, String recipient, String message) {
    this.channel = channel;
    this.recipient = recipient;
    this.message = message;
  }

  public NotificationChannel getChannel() {
    return channel;
  }

  public String getRecipient() {
    return recipient;
  }

  public String getMessage() {
    return message;
  }
}

