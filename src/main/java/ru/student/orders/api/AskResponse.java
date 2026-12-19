package ru.student.orders.api;
import java.util.List;
public record AskResponse(String answer, List<String> toolCalls) {}
