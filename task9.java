import java.security.*;

class task9 {
    public static void main(String[] args) {
        try {
            // Create a MessageDigest instance for SHA-1 algorithm
            MessageDigest md = MessageDigest.getInstance("SHA1");

            System.out.println("Message digest object info:");
            System.out.println("Algorithm = " + md.getAlgorithm());
            System.out.println("ToString = " + md.toString());

            String input = "";

            // Hash an empty string
            md.update(input.getBytes());
            byte[] output = md.digest();
            System.out.println();
            System.out.println("SHA1(\"" + input + "\") = " + bytesToHex(output));

            // Hash the output again
            md.update(input.getBytes());
            output = md.digest();
            System.out.println();
            System.out.println("SHA1(\"" + output + "\") = " + bytesToHex(output));

            // Hash alphabets a–z
            input = "abcdefghijklmnopqrstuvwxyz";
            md.update(input.getBytes());
            output = md.digest();
            System.out.println();
            System.out.println("SHA1(\"" + input + "\") = " + bytesToHex(output));
            System.out.println();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Convert byte array to hexadecimal string using a normal for loop
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < bytes.length; i++) {
            sb.append(String.format("%02x", bytes[i] & 0xff));
        }

        return sb.toString();
    }
}
