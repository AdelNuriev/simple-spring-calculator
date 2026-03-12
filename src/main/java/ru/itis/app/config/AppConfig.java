package ru.itis.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import ru.itis.app.service.*;

@Configuration
@ComponentScan(basePackages = "ru.itis.app.service")
public class AppConfig {

    @Bean
    public Parser parser() {
        return new CalculatorParser();
    }

    @Bean
    public Evaluator evaluator() {
        return new CalculatorEvaluator();
    }

    @Bean
    public Simplifier simplifier(Evaluator evaluator) {
        return new CalculatorSimplifier(evaluator);
    }

    @Bean
    public Calculator calculator(Parser parser, Simplifier simplifier, Evaluator evaluator) {
        return new SimpleCalculator(parser, simplifier, evaluator);
    }
}
