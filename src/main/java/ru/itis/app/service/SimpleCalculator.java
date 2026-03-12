package ru.itis.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class SimpleCalculator implements Calculator {

    private final Parser parser;
    private final Simplifier simplifier;
    private final Evaluator evaluator;

    @Autowired
    public SimpleCalculator(Parser parser, Simplifier simplifier, Evaluator evaluator) {
        this.parser = parser;
        this.simplifier = simplifier;
        this.evaluator = evaluator;
    }

    @Override
    public double calculate(String expression) {
        List<String> tokens = parser.parse(expression);
        List<String> simplified = simplifier.simplify(tokens);
        return evaluator.evaluate(simplified);
    }
}