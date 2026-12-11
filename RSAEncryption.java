import java.security.*;
import javax.crypto.Cipher;

public class RSAEncryption {
    public static void main(String[] args) throws Exception {

        KeyPairGenerator gen = KeyPairGenerator.getInstance("RSA");
        gen.initialize(2048);

        KeyPair pair = gen.generateKeyPair();

        PublicKey pub = pair.getPublic();
        PrivateKey pri = pair.getPrivate();

        String msg = "Hello RSA";
        System.out.println("Original: " + msg);

        Cipher c = Cipher.getInstance("RSA");

        c.init(Cipher.ENCRYPT_MODE, pub);
        byte[] encrypted = c.doFinal(msg.getBytes());

        System.out.println("Encrypted: " +
            java.util.Base64.getEncoder().encodeToString(encrypted));

        c.init(Cipher.DECRYPT_MODE, pri);
        byte[] decrypted = c.doFinal(encrypted);

        System.out.println("Decrypted: " + new String(decrypted));
    }
}