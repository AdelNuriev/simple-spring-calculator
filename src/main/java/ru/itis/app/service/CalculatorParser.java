package ru.itis.app.service;

import org.springframework.stereotype.Component;
import ru.itis.app.enums.Operations;
import java.util.ArrayList;
import java.util.List;

@Component
public class CalculatorParser implements Parser {

    public List<String> parse(String expression) {
        expression = expression.replaceAll("\\s+", "");
        List<String> parts = new ArrayList<>();

        StringBuilder currentPart = new StringBuilder();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                currentPart.append(c);
            } else if (isOperation(c) || c == '(' || c == ')') {
                if (!currentPart.isEmpty()) {
                    parts.add(currentPart.toString());
                    currentPart = new StringBuilder();
                }
                parts.add(String.valueOf(c));
            }
        }

        if (!currentPart.isEmpty()) {
            parts.add(currentPart.toString());
        }

        return parts;
    }

    private boolean isOperation(char symbol) {
        return Operations.ADD.symbolEquals(symbol) ||
                Operations.SUBTRACT.symbolEquals(symbol) ||
                Operations.MULTIPLY.symbolEquals(symbol) ||
                Operations.DIVIDE.symbolEquals(symbol);
    }
}