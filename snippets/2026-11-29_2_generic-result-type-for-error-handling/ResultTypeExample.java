// Title: Generic Result Type for Error Handling

// A generic Result type that encapsulates success or failure outcomes.
// Useful for methods that need to return either a computed value or detailed error information
// without throwing exceptions, enabling functional-style error handling and chaining.

sealed interface Result<T> permits Success, Failure {
    <U> Result<U> map(java.util.function.Function<T, U> fn);
    <U> Result<U> flatMap(java.util.function.Function<T, Result<U>> fn);
    T getOrElse(T defaultValue);
}

record Success<T>(T value) implements Result<T> {
    @Override
    public <U> Result<U> map(java.util.function.Function<T, U> fn) {
        return new Success<>(fn.apply(value));
    }

    @Override
    public <U> Result<U> flatMap(java.util.function.Function<T, Result<U>> fn) {
        return fn.apply(value);
    }

    @Override
    public T getOrElse(T defaultValue) {
        return value;
    }
}

record Failure<T>(String error) implements Result<T> {
    @Override
    public <U> Result<U> map(java.util.function.Function<T, U> fn) {
        return new Failure<>(error);
    }

    @Override
    public <U> Result<U> flatMap(java.util.function.Function<T, Result<U>> fn) {
        return new Failure<>(error);
    }

    @Override
    public T getOrElse(T defaultValue) {
        return defaultValue;
    }
}

public class ResultTypeExample {
    static Result<Integer> divide(int a, int b) {
        if (b == 0) {
            return new Failure<>("Division by zero");
        }
        return new Success<>(a / b);
    }

    static Result<Integer> parseNumber(String s) {
        try {
            return new Success<>(Integer.parseInt(s));
        } catch (NumberFormatException e) {
            return new Failure<>("Invalid number: " + s);
        }
    }

    public static void main(String[] args) {
        Result<Integer> r1 = divide(10, 2)
            .map(x -> x * 3)
            .map(x -> x + 5);
        System.out.println("10 / 2 * 3 + 5 = " + r1.getOrElse(-1));

        Result<Integer> r2 = divide(10, 0)
            .map(x -> x * 3);
        System.out.println("10 / 0 result = " + r2.getOrElse(-1));

        Result<Integer> r3 = parseNumber("42")
            .flatMap(n -> divide(100, n));
        System.out.println("100 / 42 = " + r3.getOrElse(-1));

        Result<Integer> r4 = parseNumber("abc")
            .flatMap(n -> divide(100, n));
        System.out.println("100 / abc = " + r4.getOrElse(-1));
    }
}
