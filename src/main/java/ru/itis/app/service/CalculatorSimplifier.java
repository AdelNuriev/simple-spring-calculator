package ru.itis.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class CalculatorSimplifier implements Simplifier {

    private final Evaluator evaluator;

    @Autowired
    public CalculatorSimplifier(Evaluator evaluator) {
        this.evaluator = evaluator;
    }

    public List<String> simplify(List<String> tokens) {
        List<String> simplified = new ArrayList<>(tokens);

        boolean changed;
        do {
            changed = false;
            int openBracketIndex = -1;
            int closeBracketIndex = -1;

            for (int i = 0; i < simplified.size(); i++) {
                if (simplified.get(i).equals("(")) {
                    openBracketIndex = i;
                } else if (simplified.get(i).equals(")")) {
                    closeBracketIndex = i;
                    break;
                }
            }

            if (openBracketIndex != -1 && closeBracketIndex != -1) {
                List<String> subList = simplified.subList(openBracketIndex + 1, closeBracketIndex);
                double result = evaluator.evaluateSimpleExpression(subList);

                if (closeBracketIndex >= openBracketIndex) {
                    simplified.subList(openBracketIndex, closeBracketIndex + 1).clear();
                }
                simplified.add(openBracketIndex, String.valueOf(result));
                changed = true;
            }
        } while (changed);

        while (simplified.size() > 1) {
            double result = evaluator.evaluateSimpleExpression(simplified);
            simplified.clear();
            simplified.add(String.valueOf(result));
        }

        return simplified;
    }
}