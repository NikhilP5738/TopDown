import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class TopDown {
    public static int TestResult(int R) {
        if (R >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
        return R;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int R = sc.nextInt();
        int testResult = TestResult(R);
        System.out.println(testResult);
    }
}