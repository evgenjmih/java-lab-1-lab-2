package ru.student.orders.service;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import ru.student.orders.tools.ToolCallRecorder;
import ru.student.orders.api.AskResponse;
@Service
public class SupportService {
 private final ChatClient lab1, lab2;
 public SupportService(ChatClient lab1ChatClient, ChatClient lab2ChatClient) { this.lab1=lab1ChatClient; this.lab2=lab2ChatClient; }
 public AskResponse askLab1(String q) { return ask(lab1,q); }
 public AskResponse askLab2(String q) { return ask(lab2,q); }
 private AskResponse ask(ChatClient client, String q) {
  ToolCallRecorder.drain();
  try { String answer=client.prompt().user(q).call().content(); return new AskResponse(answer, ToolCallRecorder.drain()); }
  catch (RuntimeException ex) { ToolCallRecorder.drain(); throw ex; }
 }
}
