import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Stack;


public class Main {

    public static void main(String[] args) {
        System.out.println("Задание 1: ");
        checkNumber(8);
        System.out.println();


        System.out.println("Задание 2:");
        checkName("John");
        checkName("Peter");
        System.out.println();


        System.out.println("Задание 3:");
        Integer[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
        findMultiplesOfThree(Arrays.asList(numbers));
        System.out.println();


        System.out.println("Анализ скобок");
        String correctSequence = "((())()(()))";
        String incorrectSequence = "((])()";
        String incorrectSequence1 = "(((())()";

        System.out.println("Последовательность: " + correctSequence);
        System.out.println("Является правильной? " + analyzeBracketSequence(correctSequence));

        System.out.println();

        System.out.println("Последовательность: " + incorrectSequence1);
        System.out.println("Является правильной? " + analyzeBracketSequence(incorrectSequence1));

        System.out.println();

        System.out.println("Последовательность: " + incorrectSequence);
        System.out.println("Является правильной? " + analyzeBracketSequence(incorrectSequence));

    }


    public static void checkNumber(int number) {
        if (number > 7) {
            System.out.println("Hello");
        }
    }


    public static void checkName(String name) {
        if (Objects.equals(name, "John")) {
            System.out.println("Hello, John");
        }
        else {
            System.out.println("There is no such name");
        }
    }


    public static void findMultiplesOfThree(List<Integer> numbers) {
        System.out.println("Числа, кратные 3");
        for (Integer num : numbers) {
            if (num % 3 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();
    }

    public static String analyzeBracketSequence(String sequence) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < sequence.length(); i++) {
            char currentBracket = sequence.charAt(i);

            // Если это открывающаяся скобка, кладём её в стек
            if (currentBracket == '(' || currentBracket == '[' ) {
                stack.push(currentBracket);
            }

            else if (currentBracket == ')' || currentBracket == ']' ) {
                // Если стек пуст, это означает, что закрывающая скобка появилась без пары
                if (stack.isEmpty()) {
                    return "Лишняя закрывающая скобка '" + currentBracket + "' на позиции " + (i + 1) + ". Её нужно удалить.";
                }

                // Берём последнюю открывающуюся скобку
                char lastOpenBracket = stack.pop();

                // Это случай несовпадения парных скобок
                if ((currentBracket == ')' && lastOpenBracket != '(') ||
                        (currentBracket == ']' && lastOpenBracket != '[')
                        )
                {
                    return "Несоответствие скобок на позиции " + (i + 1) + ". Ожидалась скобка '" + getMatchingOpenBracket(currentBracket) + "'. Вместо нее стоит '" + currentBracket + "'.";
                }
            }
        }

        // После цикла если стек не пуст, значит некоторые открывающиеся скобки остались без пары
        if (!stack.isEmpty()) {
            StringBuilder message = new StringBuilder("Следующие открывающиеся скобки остались без пары: ");
            while (!stack.isEmpty()) {
                message.append(stack.pop()).append(" ");
            }
            return message.toString().trim() + " .Их нужно закрыть или удалить";
        }


        return "Да";
    }

    private static char getMatchingOpenBracket(char closedBracket) {
        if (closedBracket == ')') return '(';
        if (closedBracket == ']') return '[';
        return ' ';
    }
}