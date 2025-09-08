package FizzBuzz;

public class Main {
    public static void main(String[] args) {
        FizzBuzz fizzBuzz = new FizzBuzz ();

        for (String value : fizzBuzz.getNumbers()) {
            System.out.println(value);
        }
    }
}
