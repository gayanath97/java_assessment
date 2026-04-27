package com.dce.clinic.notification;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class NotificationStrategyFactory {
  private final Map<NotificationChannel, NotificationStrategy> byChannel = new EnumMap<>(NotificationChannel.class);

  public NotificationStrategyFactory(List<NotificationStrategy> strategies) {
    for (var s : strategies) {
      byChannel.put(s.channel(), s);
    }
  }

  public NotificationStrategy get(NotificationChannel channel) {
    var strategy = byChannel.get(channel);
    if (strategy == null) {
      throw new IllegalArgumentException("No notification strategy for channel " + channel);
    }
    return strategy;
  }
}

