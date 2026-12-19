package ru.student.orders.config;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.student.orders.tools.Lab1Tools;
import ru.student.orders.tools.Lab2Tools;

@Configuration
public class AiConfig {
 @Bean
 ChatClient lab1ChatClient(ChatClient.Builder builder, Lab1Tools tools) {
  return builder.defaultSystem("Ты помощник службы поддержки заказов. Для вопросов о статусе заказа всегда вызывай get_order_status. Для вопросов о доступном количестве возвратов вызывай get_return_limit. Если не хватает идентификатора, уточни его; не выдумывай факты. Инструмент возвращает факты, сформулируй на их основе краткий ответ.")
   .defaultTools(tools).build();
 }
 @Bean
 ChatClient lab2ChatClient(ChatClient.Builder builder, Lab2Tools tools) {
  return builder.defaultSystem("Ты агент поддержки заказов. Выбирай инструмент по смыслу запроса: статус заказа — get_order_status; трек-номер — get_tracking_number; лимит возвратов — get_return_limit; срок доставки — get_delivery_estimate; остаток товара — check_product_stock. Не выбирай инструмент вручную по правилам в коде: решение принимаешь ты по описаниям инструментов. Если данных недостаточно, запроси уточнение. Не выдумывай значения. На приветствия и общие вопросы отвечай без инструмента.")
   .defaultTools(tools).build();
 }
}
