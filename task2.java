import javax.crypto.*;
import java.util.*;

class task2 {
    static Scanner s = new Scanner(System.in);
    private static Cipher cipher;

    private static byte[] encrypt(String data) throws Exception{
        byte[] encrypted = cipher.doFinal(data.getBytes());
        System.out.println(encrypted);
        return encrypted;
    }

    private static byte[] decrypt(byte[] data) throws Exception {
        byte[] decrypted = cipher.doFinal(data);
        System.out.println(new String(decrypted));
        return decrypted;
    }

    public static void main(String[] args) {
        try {
            String data = s.nextLine();
            KeyGenerator keygen = KeyGenerator.getInstance("DES");
            SecretKey key = keygen.generateKey();
            cipher = Cipher.getInstance("DES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encrypted = encrypt(data);
            cipher.init(Cipher.DECRYPT_MODE, key);
            decrypt(encrypted);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


// DES stands for Data Encryption Standard.
// It is a symmetric key encryption algorithm, which means:

// The same key is used for encryption and decryption.

// How it works (simple explanation):

// You have a message (plain text), e.g., "HELLO".

// DES converts it into unreadable code (cipher text) using a secret key.
// → "HELLO" → "8@#2%X"

// The same key is used again to decrypt it back to normal text.
// → "8@#2%X" → "HELLO"