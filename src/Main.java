import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //Task 1: Check the number
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();
        if (number > 7) {
            System.out.println("Hello");
        }

        //Task 2 : Check the name
        System.out.print("Enter your name: ");
        String name = scanner.next();
        if (name.equals("John")) {
            System.out.println("Hello, John");
        } else {
            System.out.println("There is no such name");
        }

        //Task 3: Find numbers divisible by 3
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        int[] numbers = new int[size];

        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        System.out.println("Numbers divisible by 3:");
        for (int i = 0; i < size; i++) {
            if (numbers[i] % 3 == 0) {
                System.out.println(numbers[i]);
            }
        }
        scanner.close();
    }
    // Task 4: Bracket Sequence
//  [((())()(())]]  Can this sequence be considered correct?  Answer: No, the given sequence is incorrect. There is one additional square bracket and one missing bracket.
// If the answer to the previous question is “no”, then what needs to be changed in it to make it correct? Answer: Add one closing parenthesis ')' and remove one extra closing square bracket ']'. [((())()(()))]
}