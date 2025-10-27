package anywheresoftware.b4a.objects;

import android.text.TextUtils;
import android.util.Log;
import anywheresoftware.b4a.BA;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;

@BA.Hide
/* loaded from: classes.dex */
public class IBSecurity {
    private static final String KEY_FACTORY_ALGORITHM = "RSA";
    private static final String SIGNATURE_ALGORITHM = "SHA1withRSA";
    private static final String TAG = "IABUtil/Security";

    public static boolean verifyPurchase(String base64PublicKey, String signedData, String signature) {
        if (!TextUtils.isEmpty(signedData) && !TextUtils.isEmpty(base64PublicKey) && !TextUtils.isEmpty(signature)) {
            PublicKey key = generatePublicKey(base64PublicKey);
            return verify(key, signedData, signature);
        }
        Log.e(TAG, "Purchase verification failed: missing data.");
        return false;
    }

    public static PublicKey generatePublicKey(String encodedPublicKey) {
        try {
            byte[] e = B64.decode(encodedPublicKey);
            KeyFactory keyFactory = KeyFactory.getInstance(KEY_FACTORY_ALGORITHM);
            return keyFactory.generatePublic(new X509EncodedKeySpec(e));
        } catch (Base64DecoderException var5) {
            Log.e(TAG, "Base64 decoding failed.");
            throw new IllegalArgumentException(var5);
        } catch (NoSuchAlgorithmException var3) {
            throw new RuntimeException(var3);
        } catch (InvalidKeySpecException var4) {
            Log.e(TAG, "Invalid key specification.");
            throw new IllegalArgumentException(var4);
        }
    }

    public static boolean verify(PublicKey publicKey, String signedData, String signature) {
        try {
            Signature e = Signature.getInstance(SIGNATURE_ALGORITHM);
            e.initVerify(publicKey);
            e.update(signedData.getBytes());
            if (!e.verify(B64.decode(signature))) {
                Log.e(TAG, "Signature verification failed.");
                return false;
            }
            return true;
        } catch (Base64DecoderException e2) {
            Log.e(TAG, "Base64 decoding failed.");
            return false;
        } catch (InvalidKeyException e3) {
            Log.e(TAG, "Invalid key specification.");
            return false;
        } catch (NoSuchAlgorithmException e4) {
            Log.e(TAG, "NoSuchAlgorithmException.");
            return false;
        } catch (SignatureException e5) {
            Log.e(TAG, "Signature exception.");
            return false;
        }
    }
}
