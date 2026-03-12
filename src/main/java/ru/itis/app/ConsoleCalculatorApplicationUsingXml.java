package ru.itis.app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import ru.itis.app.service.Calculator;

import java.util.Scanner;

public class ConsoleCalculatorApplicationUsingXml {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        Calculator calculator = context.getBean(Calculator.class);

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
