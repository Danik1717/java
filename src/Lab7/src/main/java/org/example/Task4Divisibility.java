package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.IntPredicate;

public class Task4Divisibility {
    private static final Logger logger = LogManager.getLogger(Task4Divisibility.class);

    @FunctionalInterface
    public interface NumberCheck {
        boolean check(int number);
    }

    private final NumberCheck customRule = n -> n % 13 == 0;
    private final IntPredicate builtInRule = n -> n % 13 == 0;

    public boolean checkWithCustomInterface(int number) {
        boolean result = customRule.check(number);
        logger.info("[Task 4 - Custom] Number {} divisible by 13: {}", number, result);
        return result;
    }

    public boolean checkWithBuiltInInterface(int number) {
        boolean result = builtInRule.test(number);
        logger.info("[Task 4 - BuiltIn] Number {} divisible by 13: {}", number, result);
        return result;
    }
}
