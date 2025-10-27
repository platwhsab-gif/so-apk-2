package okhttp3;

import java.io.UnsupportedEncodingException;
import okio.ByteString;
import org.apache.commons.net.ftp.FTP;

/* loaded from: classes.dex */
public final class Credentials {
    private Credentials() {
    }

    public static String basic(String userName, String password) {
        try {
            String usernameAndPassword = userName + ":" + password;
            byte[] bytes = usernameAndPassword.getBytes(FTP.DEFAULT_CONTROL_ENCODING);
            String encoded = ByteString.of(bytes).base64();
            return "Basic " + encoded;
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError();
        }
    }
}
