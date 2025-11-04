package org.example.polishnotationcalculatorpp;

import java.util.EmptyStackException;
import java.util.Stack;

public class Calculator {

    public int priority(char c) {
        if (c == '+' || c == '-') {
            return 1;
        }
        if (c == '*' || c == '/') {
            return 2;
        }
        return 0;
    }

    public String convertToPostfix(String expr) throws IllegalArgumentException {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        String input = expr + ";";

        int i = 0;
        char c = input.charAt(i);
        while (c != ';') {
            c = input.charAt(i);

            if (Character.isDigit(c)) {
                if (result.length() > 0 && !Character.isDigit(result.charAt(result.length() - 1))) {
                    result.append(" ");
                }
                result.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(" ");
                    result.append(stack.pop());
                }
                if (!stack.isEmpty()) {
                    stack.pop(); // удаляем '('
                } else {
                    throw new IllegalArgumentException("Несогласованные скобки");
                }
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                if (result.length() > 0) {
                    result.append(" ");
                }
                while (!stack.isEmpty() && stack.peek() != '(' && priority(c) <= priority(stack.peek())) {
                    result.append(stack.pop());
                    result.append(" ");
                }
                stack.push(c);
            }
            i++;
            if (i >= input.length()) break;
        }

        while (!stack.isEmpty()) {
            result.append(" ");
            result.append(stack.pop());
        }

        return result.toString().trim();
    }

    public double evaluatePostfix(String expr) throws IllegalArgumentException {
        Stack<Double> stack = new Stack<>();
        String input = expr + " ";

        int i = 0;
        while (i < input.length()) {
            if (input.charAt(i) == ' ') {
                i++;
                continue;
            }

            if (Character.isDigit(input.charAt(i))) {
                double num = 0;
                while (i < input.length() && Character.isDigit(input.charAt(i))) {
                    num = num * 10 + (input.charAt(i) - '0');
                    i++;
                }
                stack.push(num);
            } else {
                if (stack.isEmpty())
                    throw new IllegalArgumentException("Неверный ввод: недостаточно операндов");
                double b = stack.pop();

                if (stack.isEmpty())
                    throw new IllegalArgumentException("Неверный ввод: недостаточно операндов");
                double a = stack.pop();

                switch (input.charAt(i)) {
                    case '+':
                        stack.push(a + b);
                        break;
                    case '-':
                        stack.push(a - b);
                        break;
                    case '*':
                        stack.push(a * b);
                        break;
                    case '/':
                        if (b == 0)
                            throw new IllegalArgumentException("Деление на ноль");
                        stack.push(a / b);
                        break;
                    default:
                        throw new IllegalArgumentException("Неизвестный оператор: " + input.charAt(i));
                }
                i++;
            }
        }

        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Неверное выражение");
        }

        return stack.pop();
    }
}