package ru.itis.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.itis.app.config.AppConfig;
import ru.itis.app.service.Calculator;

import java.util.Scanner;

public class ConsoleCalculatorApplicationUsingAppConfig {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Calculator calculator = context.getBean("simpleCalculator", Calculator.class);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            String expression = scanner.nextLine();

            try {
                double result = calculator.calculate(expression);
                System.out.println(result);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
