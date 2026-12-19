package ru.student.orders;
import org.junit.jupiter.api.Test;
import ru.student.orders.tools.OrderData;
import static org.junit.jupiter.api.Assertions.*;
class OrderDataTest {
 @Test void knownOrderExists() { assertEquals("Передан в доставку", new OrderData().get("7700-1234").status()); }
 @Test void unknownOrderIsNull() { assertNull(new OrderData().get("unknown")); }
}
