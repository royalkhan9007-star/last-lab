package task3;

import java.util.Scanner;
import java.util.Stack;

public class InfixToPrefix {

    // Step 1: Function to get precedence of operators
    private static int precedence(char ch) {
        switch (ch) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return -1;
    }

    // Step 2: Function to convert infix to postfix
    private static String infixToPostfix(String expression) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);

            if (c == ' ') continue; // ignore spaces

            // If operand, add to result
            if (Character.isLetterOrDigit(c)) {
                result.append(c);
            }
            // If '(', push to stack
            else if (c == '(') {
                stack.push(c);
            }
            // If ')', pop until '('
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    result.append(stack.pop());
                }
                if (!stack.isEmpty()) stack.pop();
            }
            // If operator
            else {
                while (!stack.isEmpty() && precedence(c) <= precedence(stack.peek())) {
                    result.append(stack.pop());
                }
                stack.push(c);
            }
        }

        // Pop remaining operators
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }

    // Step 3: Function to reverse a string and swap parentheses
    private static String reverseAndSwap(String expr) {
        StringBuilder reversed = new StringBuilder();
        for (int i = expr.length() - 1; i >= 0; i--) {
            char c = expr.charAt(i);
            if (c == '(')
                reversed.append(')');
            else if (c == ')')
                reversed.append('(');
            else
                reversed.append(c);
        }
        return reversed.toString();
    }

    // Step 4: Function to convert infix to prefix
    public static String infixToPrefix(String infix) {
        // Step 1 & 2: Reverse + swap brackets
        String reversed = reverseAndSwap(infix);

        // Step 3: Convert reversed infix to postfix
        String postfix = infixToPostfix(reversed);

        // Step 4: Reverse postfix to get prefix
        String prefix = new StringBuilder(postfix).reverse().toString();

        return prefix;
    }

    // Main Method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an infix expression (e.g., A + B * C): ");
        String infix = sc.nextLine();

        String prefix = infixToPrefix(infix);
        System.out.println("Prefix Expression: " + prefix);
        sc.close();
    }
}


