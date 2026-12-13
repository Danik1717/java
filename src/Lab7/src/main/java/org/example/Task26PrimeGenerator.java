package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Arrays;
import java.util.function.IntSupplier;
import java.util.stream.IntStream;

public class Task26PrimeGenerator {
    private static final Logger logger = LogManager.getLogger(Task26PrimeGenerator.class);

    @FunctionalInterface
    public interface NextPrimeSupplier {
        int nextPrime();
    }

    public int[] generateWithCustomInterface(int n) {
        validateCount(n, "Custom");
        int[] current = {2};

        NextPrimeSupplier customSupplier = () -> {
            int candidate = current[0];
            while (!isPrime(candidate)) {
                candidate++;
            }
            current[0] = candidate + 1;
            return candidate;
        };

        int[] primes = IntStream.generate(customSupplier::nextPrime)
                .limit(n)
                .toArray();
        logger.info("[Task 26 - Custom] Generated first {} primes: {}", n, Arrays.toString(primes));
        return primes;
    }

    public int[] generateWithBuiltInInterface(int n) {
        validateCount(n, "BuiltIn");
        int[] current = {2};

        IntSupplier builtInSupplier = () -> {
            int candidate = current[0];
            while (!isPrime(candidate)) {
                candidate++;
            }
            current[0] = candidate + 1;
            return candidate;
        };

        int[] primes = IntStream.generate(builtInSupplier)
                .limit(n)
                .toArray();
        logger.info("[Task 26 - BuiltIn] Generated first {} primes: {}", n, Arrays.toString(primes));
        return primes;
    }

    private void validateCount(int n, String mode) {
        if (n < 0) {
            logger.error("[Task 26 - {}] Invalid count N: {}", mode, n);
            throw new IllegalArgumentException("Count N cannot be negative");
        }
    }

    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }
}
