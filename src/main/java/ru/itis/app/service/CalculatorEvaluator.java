package ru.itis.app.service;

import org.springframework.stereotype.Component;
import ru.itis.app.enums.Operations;

import java.util.ArrayList;
import java.util.List;

@Component
public class CalculatorEvaluator implements Evaluator {

    public double evaluateSimpleExpression(List<String> tokens) {
        List<String> expression = new ArrayList<>(tokens);

        for (int i = 0; i < expression.size(); i++) {
            String token = expression.get(i);
            if (Operations.MULTIPLY.symbolEquals(token.charAt(0)) ||
                    Operations.DIVIDE.symbolEquals(token.charAt(0))) {

                double left = Double.parseDouble(expression.get(i - 1));
                double right = Double.parseDouble(expression.get(i + 1));
                double result;

                if (Operations.MULTIPLY.symbolEquals(token.charAt(0))) {
                    result = left * right;
                } else {
                    if (right == 0) throw new ArithmeticException("Деление на ноль");
                    result = left / right;
                }

                expression.set(i - 1, String.valueOf(result));
                expression.remove(i);
                expression.remove(i);
                i--;
            }
        }

        double result = Double.parseDouble(expression.get(0));
        for (int i = 1; i < expression.size(); i += 2) {
            String operator = expression.get(i);
            double nextNumber = Double.parseDouble(expression.get(i + 1));

            if (Operations.ADD.symbolEquals(operator.charAt(0))) {
                result += nextNumber;
            } else if (Operations.SUBTRACT.symbolEquals(operator.charAt(0))) {
                result -= nextNumber;
            }
        }

        return result;
    }

    public double evaluate(List<String> tokens) {
        return Double.parseDouble(tokens.get(0));
    }
}