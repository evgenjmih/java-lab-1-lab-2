package ru.student.orders.api;
import jakarta.validation.constraints.NotBlank;
public record AskRequest(@NotBlank String question) {}
