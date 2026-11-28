package shop.tantangan;

import shop.model.Order;
import shop.model.Address;
import shop.service.Notifier;
import shop.notify.SmsChannel;
import shop.notify.WhatsAppChannel;
import shop.notify.NotificationChannel;
import java.util.List;

public class TantanganB {
    public static void main(String[] args) {
        Order order = new Order(
                "ORD-DEMO",
                new Address("Gina", "Padang")
        );

        List<NotificationChannel> channels = List.of(
                new SmsChannel(),
                new WhatsAppChannel()
        );

        Notifier notifier = new Notifier(channels);
        notifier.notifyPaid(order, 95000);
    }
}