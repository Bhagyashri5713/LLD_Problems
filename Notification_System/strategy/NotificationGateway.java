package Notification_System.strategy;

import Notification_System.entities.*
;
public interface NotificationGateway {
    void send(Notification notification) throws DeliveryException;
}

