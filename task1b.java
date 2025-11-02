import java.util.*;

class task1b {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        String encrypt = encrypt();
        String decrypt = decrypt(encrypt);
        System.out.println("The encrypted data is: " + encrypt);
        System.out.println("The decrypted data is: " + decrypt);
    }

    public static String encrypt() {
        String encrypt = "";
        String a = "abcdefghijklmnopqrstuvwxyz";
        String b = "zyxwvutsrqponmlkjihgfedcba";
        
        System.out.print("Enter any string: ");
        String str = sc.nextLine();
        char c;

        for (int i = 0; i < str.length(); i++) {
            c = str.charAt(i);
            int j = a.indexOf(c);
            encrypt = encrypt + b.charAt(j);
        }

        return encrypt;
    }

    public static String decrypt(String encrypt) {
        String a = "abcdefghijklmnopqrstuvwxyz";
        String b = "zyxwvutsrqponmlkjihgfedcba";
        String decrypt = "";
        char c;

        for (int i = 0; i < encrypt.length(); i++) {
            c = encrypt.charAt(i);
            int j = a.indexOf(c);
            decrypt = decrypt + b.charAt(j);
        }

        return decrypt;
    }
}
