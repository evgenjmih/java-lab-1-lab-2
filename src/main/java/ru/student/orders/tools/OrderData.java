package ru.student.orders.tools;
import java.util.Map;
import org.springframework.stereotype.Component;
@Component
public class OrderData {
 public record Order(String status, String tracking, String delivery, int returnLimit) {}
 public final Map<String,Order> orders = Map.of(
  "7700-1234", new Order("Передан в доставку", "RU123456789", "2026-12-22", 3),
  "7700-1235", new Order("Собирается на складе", "ещё не присвоен", "2026-12-24", 2),
  "7700-1236", new Order("Доставлен", "RU987654321", "2026-12-15", 4),
  "7700-1237", new Order("Задержан перевозчиком", "RU555111222", "2026-12-27", 1),
  "7700-1238", new Order("Ожидает получения", "RU333222111", "2026-12-20", 2)
 );
 public final Map<String,Integer> stock = Map.of("SKU-100", 12, "SKU-200", 0, "SKU-300", 4, "SKU-400", 27, "SKU-500", 1);
 public Order get(String id) { return orders.get(id); }
}
