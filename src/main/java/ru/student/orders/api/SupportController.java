package ru.student.orders.api;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import ru.student.orders.service.SupportService;
@RestController
public class SupportController {
 private final SupportService service;
 public SupportController(SupportService service) { this.service=service; }
 @PostMapping("/support/ask") public AskResponse askLab1(@Valid @RequestBody AskRequest request) { return service.askLab1(request.question()); }
 @PostMapping("/ask") public AskResponse askLab2(@Valid @RequestBody AskRequest request) { return service.askLab2(request.question()); }
}
