package ru.itis.app.service;

import java.util.List;

public interface Evaluator {
    double evaluate(List<String> tokens);
    double evaluateSimpleExpression(List<String> tokens);
}
