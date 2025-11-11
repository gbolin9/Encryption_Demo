import java.security.*;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

public class asym_sym_simpletest{

    public static void main(String[] args) throws NoSuchAlgorithmException, Exception {

        //String message = "This is a message to test symetric encryption"; //This was a placeholder for message to be encrypted
        //String encryptedMessage = ""; //String used to display the ciphertext
        //String decryptedMessage = ""; //String used to display the decrypted plaintext
       
        //SecretKey secretKey = generateSecretKey(); //Used in symetric encryption
        //KeyPair keyPair = generateKeyPair();       //Used in asymetric encryption


        //encryptedMessage = symmetricEncryption(message, secretKey);          //Methods used for symetric encryption
        //decryptedMessage = symmetricDecryption(encryptedMessage, secretKey);


        //encryptedMessage = asymetricEncryption(message, keyPair);            //Methods used for symetric encryption
        //decryptedMessage = asymetricDecryption(encryptedMessage, keyPair);




    }

    public static SecretKey generateSecretKey() throws NoSuchAlgorithmException {

        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128);
        SecretKey secretKey = keyGenerator.generateKey();
        return secretKey;

    }

    public static String symmetricEncryption(String message, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encryptedBytes = cipher.doFinal(message.getBytes());
        String encryptedMessage = Base64.getEncoder().encodeToString(encryptedBytes);
        return encryptedMessage;

    }

    public static String symmetricDecryption(String encryptedMessage, SecretKey secretKey) throws Exception {

        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMessage));
        String decryptedMessage = new String(decryptedBytes);

        return decryptedMessage;
    }

    public static KeyPair generateKeyPair() throws Exception{

        KeyPairGenerator generateKey = KeyPairGenerator.getInstance("RSA");
        generateKey.initialize(2048);
        KeyPair keyPair = generateKey.generateKeyPair();
        return keyPair ;


    }

    public static String asymetricEncryption(String message,KeyPair keyPair) throws Exception {
        PublicKey publicKey = keyPair.getPublic();
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, publicKey);
        byte[] encryptedBytes = cipher.doFinal(message.getBytes());
        String encryptedMessage = Base64.getEncoder().encodeToString(encryptedBytes);
        return encryptedMessage;

    }

    public static String asymetricDecryption(String encryptedMessage, KeyPair keyPair) throws Exception {
        PrivateKey privatKey = keyPair.getPrivate();
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, privatKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMessage));
        String decryptedMessage = new String(decryptedBytes);
        return decryptedMessage ;
    }
    
}
