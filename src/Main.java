//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        int luckyNum = 7;
        int evenOdd = 0;

        evenOdd = luckyNum % 2;

        System.out.println("The number is " + luckyNum);
        System.out.println("The modulo is " + evenOdd);
        System.out.println("..." + luckyNum + " is odd...");
    }
}