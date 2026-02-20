import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Parameters {
    public static int LargerNumber(int a, int b) {
        return Math.max(a, b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int result = LargerNumber(sc.nextInt(), sc.nextInt());
        System.out.println(result);
    }
}