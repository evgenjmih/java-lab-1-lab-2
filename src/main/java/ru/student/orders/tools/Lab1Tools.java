package ru.student.orders.tools;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
@Component
public class Lab1Tools {
 private final OrderData data;
 public Lab1Tools(OrderData data) { this.data = data; }
 @Tool(name="get_order_status", description="Вызывай, когда пользователь спрашивает, где находится заказ, каков его текущий статус или что происходит с заказом. Нужен номер заказа.")
 public String getOrderStatus(@ToolParam(description="Номер заказа, например 7700-1234") String orderId) {
  ToolCallRecorder.record("get_order_status");
  var order = data.get(orderId);
  return order == null ? "Заказ " + orderId + " не найден." : "Заказ " + orderId + ": статус — " + order.status() + ".";
 }
 @Tool(name="get_return_limit", description="Вызывай, когда пользователь спрашивает, сколько возвратов ему доступно за год или может ли он оформить ещё один возврат. Нужен ID клиента.")
 public String getReturnLimit(@ToolParam(description="Идентификатор клиента, например C-42") String customerId) {
  ToolCallRecorder.record("get_return_limit");
  return switch(customerId) { case "C-42" -> "Клиент C-42: доступно 2 возврата в текущем году."; case "C-17" -> "Клиент C-17: доступно 0 возвратов в текущем году."; case "C-99" -> "Клиент C-99: доступно 4 возврата в текущем году."; default -> "Данные о лимите возвратов клиента " + customerId + " не найдены."; };
 }
}
