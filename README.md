# Spring AI — поддержка заказов (лабораторные 1 и 2)

## Стек
Java 25, Spring Boot 4.1.1, Spring AI 2.0.1, GigaChat-2, Maven.

Установите переменную окружения `GIGACHAT_API_KEY`

## API
Лабораторная 1:
```bash
curl -X POST http://localhost:8080/support/ask -H 'Content-Type: application/json' -d '{"question":"Где мой заказ 7700-1234?"}'
```
Лабораторная 2:
```bash
curl -X POST http://localhost:8080/ask -H 'Content-Type: application/json' -d '{"question":"Какой трек-номер у заказа 7700-1234?"}'
```
Ответ содержит `answer` и `toolCalls` (для аудита вызова инструмента).

## Тестирование
`testdata/lab2-testset.csv` содержит размеченный набор из 35 запросов. Выполните три прогона:
```bash
python scripts/run_tests.py --url http://localhost:8080/ask --runs 3 --temperature 0.0
```
Скрипт сохраняет `logs/run-*.csv` и считает:
- точность выбора инструмента: совпадения expected_tool среди 30 запросов, где инструмент нужен / 30;
- точность ответов: ответы, содержащие expected_answer / 35;
- корректные ответы без инструмента отдельно.

## Структура
- `/support/ask` — два инструмента (ЛР №1).
- `/ask` — пять инструментов (ЛР №2).
- `testdata/` — фиксированный тестовый набор.
- `scripts/run_tests.py` — три прогона, логи и расчёт метрик.
- `reports/` — отчёты и шаблоны фиксации результатов.
