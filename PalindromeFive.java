public class PalindromeFive {
    public static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;
        while (num > 0) {
            reversed = reversed * 10 + (num % 10);
            num /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        int count = 0;
        int candidate = 1;
        while (count < 5) {
            if (isPalindrome(candidate)) {
                System.out.println(candidate);
                count++;
            }
            candidate++;
        }
    }
}
