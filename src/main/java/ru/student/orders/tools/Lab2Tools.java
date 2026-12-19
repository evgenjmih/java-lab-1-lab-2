package ru.student.orders.tools;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;
@Component
public class Lab2Tools {
 private final OrderData data;
 public Lab2Tools(OrderData data) { this.data = data; }
 @Tool(name="get_order_status", description="Вызывай, когда пользователь спрашивает текущий статус, местонахождение или этап обработки конкретного заказа. Требуется номер заказа.")
 public String getOrderStatus(@ToolParam(description="Номер заказа") String orderId) {
  ToolCallRecorder.record("get_order_status"); var o=data.get(orderId);
  return o==null ? "Заказ "+orderId+" не найден." : "Заказ "+orderId+": статус — "+o.status()+".";
 }
 @Tool(name="get_tracking_number", description="Вызывай, когда пользователь просит именно трек-номер или код отслеживания доставки конкретного заказа. Требуется номер заказа.")
 public String getTrackingNumber(@ToolParam(description="Номер заказа") String orderId) {
  ToolCallRecorder.record("get_tracking_number"); var o=data.get(orderId);
  return o==null ? "Заказ "+orderId+" не найден." : "Заказ "+orderId+": трек-номер — "+o.tracking()+".";
 }
 @Tool(name="get_return_limit", description="Вызывай, когда пользователь спрашивает о количестве оставшихся возвратов за год или возможности оформить возврат. Требуется ID клиента.")
 public String getReturnLimit(@ToolParam(description="ID клиента, например C-42") String customerId) {
  ToolCallRecorder.record("get_return_limit");
  return switch(customerId) { case "C-42" -> "Клиент C-42: доступно 2 возврата в текущем году."; case "C-17" -> "Клиент C-17: доступно 0 возвратов в текущем году."; case "C-99" -> "Клиент C-99: доступно 4 возврата в текущем году."; default -> "Данные о лимите возвратов клиента "+customerId+" не найдены."; };
 }
 @Tool(name="get_delivery_estimate", description="Вызывай, когда пользователь спрашивает ожидаемую дату или срок доставки конкретного заказа. Требуется номер заказа.")
 public String getDeliveryEstimate(@ToolParam(description="Номер заказа") String orderId) {
  ToolCallRecorder.record("get_delivery_estimate"); var o=data.get(orderId);
  return o==null ? "Заказ "+orderId+" не найден." : "Ожидаемая дата доставки заказа "+orderId+" — "+o.delivery()+".";
 }
 @Tool(name="check_product_stock", description="Вызывай, когда пользователь спрашивает о наличии или количестве товара на складе. Требуется артикул SKU.")
 public String checkProductStock(@ToolParam(description="Артикул товара, например SKU-100") String sku) {
  ToolCallRecorder.record("check_product_stock"); Integer n=data.stock.get(sku);
  return n==null ? "Товар "+sku+" не найден." : "Остаток товара "+sku+" на складе: "+n+" шт.";
 }
}
