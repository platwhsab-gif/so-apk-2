package org.apache.commons.net.pop3;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.net.util.Base64;

/* loaded from: classes.dex */
public class ExtendedPOP3Client extends POP3SClient {
    private static /* synthetic */ int[] $SWITCH_TABLE$org$apache$commons$net$pop3$ExtendedPOP3Client$AUTH_METHOD;

    static /* synthetic */ int[] $SWITCH_TABLE$org$apache$commons$net$pop3$ExtendedPOP3Client$AUTH_METHOD() {
        int[] iArr = $SWITCH_TABLE$org$apache$commons$net$pop3$ExtendedPOP3Client$AUTH_METHOD;
        if (iArr == null) {
            iArr = new int[AUTH_METHOD.valuesCustom().length];
            try {
                iArr[AUTH_METHOD.CRAM_MD5.ordinal()] = 2;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[AUTH_METHOD.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e2) {
            }
            $SWITCH_TABLE$org$apache$commons$net$pop3$ExtendedPOP3Client$AUTH_METHOD = iArr;
        }
        return iArr;
    }

    public boolean capa() throws IOException {
        return sendCommand(12) == 0;
    }

    public boolean auth(AUTH_METHOD method, String username, String password) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        if (sendCommand(13, method.getAuthName()) != 2) {
            return false;
        }
        switch ($SWITCH_TABLE$org$apache$commons$net$pop3$ExtendedPOP3Client$AUTH_METHOD()[method.ordinal()]) {
            case 1:
                if (sendCommand(new String(Base64.encodeBase64(("\u0000" + username + "\u0000" + password).getBytes()))) == 0) {
                    break;
                }
                break;
            case 2:
                byte[] serverChallenge = Base64.decodeBase64(getReplyString().substring(2).trim());
                Mac hmac_md5 = Mac.getInstance("HmacMD5");
                hmac_md5.init(new SecretKeySpec(password.getBytes(), "HmacMD5"));
                byte[] hmacResult = _convertToHexString(hmac_md5.doFinal(serverChallenge)).getBytes();
                byte[] usernameBytes = username.getBytes();
                byte[] toEncode = new byte[usernameBytes.length + 1 + hmacResult.length];
                System.arraycopy(usernameBytes, 0, toEncode, 0, usernameBytes.length);
                toEncode[usernameBytes.length] = 32;
                System.arraycopy(hmacResult, 0, toEncode, usernameBytes.length + 1, hmacResult.length);
                if (sendCommand(new String(Base64.encodeBase64(toEncode))) == 0) {
                    break;
                }
                break;
        }
        return false;
    }

    private String _convertToHexString(byte[] a) {
        StringBuilder result = new StringBuilder(a.length * 2);
        for (int i = 0; i < a.length; i++) {
            if ((a[i] & 255) <= 15) {
                result.append("0");
            }
            result.append(Integer.toHexString(a[i] & 255));
        }
        return result.toString();
    }

    public enum AUTH_METHOD {
        PLAIN("PLAIN"),
        CRAM_MD5("CRAM-MD5");

        private final String methodName;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static AUTH_METHOD[] valuesCustom() {
            AUTH_METHOD[] auth_methodArrValuesCustom = values();
            int length = auth_methodArrValuesCustom.length;
            AUTH_METHOD[] auth_methodArr = new AUTH_METHOD[length];
            System.arraycopy(auth_methodArrValuesCustom, 0, auth_methodArr, 0, length);
            return auth_methodArr;
        }

        AUTH_METHOD(String methodName) {
            this.methodName = methodName;
        }

        public final String getAuthName() {
            return this.methodName;
        }
    }
}
