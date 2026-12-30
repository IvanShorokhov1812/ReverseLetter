import java.util.Scanner;

public class ReverseLetter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку, которую нужно перевернуть: ");
        String a = sc.nextLine();
        sc.close();
        String result = reverse(a);

        System.out.println(result);
    }

    public static String reverse(String a) {
        char[] chars = a.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (!Character.isLetter(chars[left])) {
                left++;
            } else if (!Character.isLetter(chars[right])) {
                right--;
            } else {
                char tmp = chars[left];
                chars[left] = chars[right];
                chars[right] = tmp;

                left++;
                right--;
            }
        }

        return new String(chars);
    }
}