package ru.student.orders.tools;
import java.util.ArrayList;
import java.util.List;
public final class ToolCallRecorder {
 private static final ThreadLocal<List<String>> CALLS = ThreadLocal.withInitial(ArrayList::new);
 private ToolCallRecorder() {}
 public static void record(String name) { CALLS.get().add(name); }
 public static List<String> drain() { List<String> result = List.copyOf(CALLS.get()); CALLS.remove(); return result; }
}
