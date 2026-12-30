public class ReverseLetter {

    public static void main(String[] args) {
        String a = "J@va the be$t!123";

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