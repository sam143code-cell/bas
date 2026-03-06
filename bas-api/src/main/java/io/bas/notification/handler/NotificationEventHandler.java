package io.bas.notification.handler;

import io.bas.notification.model.NotificationEvent;

public interface NotificationEventHandler {
  void handle(NotificationEvent event);
}
