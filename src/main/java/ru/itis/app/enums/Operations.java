package ru.itis.app.enums;

import java.util.Arrays;
import java.util.List;

public enum Operations {
    ADD('+'),
    SUBTRACT('-'),
    MULTIPLY('*', '•', '×'),
    DIVIDE('/', '÷', ':');

    private final List<Character> operationSymbols;

    Operations(Character... operationSymbols) {
        this.operationSymbols = Arrays.asList(operationSymbols);
    }

    public boolean symbolEquals(Character symbol) {
        return symbol != null && operationSymbols.contains(symbol);
    }
}
