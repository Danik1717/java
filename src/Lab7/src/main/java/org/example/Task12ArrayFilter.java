package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.function.UnaryOperator;

public class Task12ArrayFilter {
    private static final Logger logger = LogManager.getLogger(Task12ArrayFilter.class);

    @FunctionalInterface
    public interface ArrayTransformer {
        int[] transform(int[] array);
    }

    private final ArrayTransformer customTransformer = arr -> {
        int[] oddOnly = Arrays.stream(arr)
                .filter(x -> x % 2 != 0)
                .toArray();
        return Arrays.copyOf(oddOnly, arr.length);
    };

    private final UnaryOperator<int[]> builtInTransformer = arr -> {
        int[] oddOnly = Arrays.stream(arr)
                .filter(x -> x % 2 != 0)
                .toArray();
        return Arrays.copyOf(oddOnly, arr.length);
    };

    public int[] processWithCustomInterface(int[] array) {
        if (array == null) {
            logger.error("[Task 12 - Custom] Input array is null");
            throw new IllegalArgumentException("Array cannot be null");
        }
        int[] result = customTransformer.transform(array);
        logger.info("[Task 12 - Custom] Input: {} -> Output: {}", Arrays.toString(array), Arrays.toString(result));
        return result;
    }

    public int[] processWithBuiltInInterface(int[] array) {
        if (array == null) {
            logger.error("[Task 12 - BuiltIn] Input array is null");
            throw new IllegalArgumentException("Array cannot be null");
        }
        int[] result = builtInTransformer.apply(array);
        logger.info("[Task 12 - BuiltIn] Input: {} -> Output: {}", Arrays.toString(array), Arrays.toString(result));
        return result;
    }
}