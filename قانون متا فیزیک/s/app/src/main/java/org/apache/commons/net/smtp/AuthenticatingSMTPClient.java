package org.apache.commons.net.smtp;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.io.CRLFLineReader;
import org.apache.commons.net.util.Base64;
import org.apache.commons.net.util.SSLContextUtils;

/* loaded from: classes.dex */
public class AuthenticatingSMTPClient extends SMTPClient {
    public AuthenticatingSMTPClient() throws NoSuchAlgorithmException {
        super("UTF8");
    }

    public int ehlo(String hostname) throws IOException {
        return sendCommand(15, hostname);
    }

    public boolean elogin(String hostname) throws IOException {
        return SMTPReply.isPositiveCompletion(ehlo(hostname));
    }

    public boolean elogin() throws IOException {
        InetAddress host = getLocalAddress();
        String name = host.getHostName();
        if (name == null) {
            return false;
        }
        return SMTPReply.isPositiveCompletion(ehlo(name));
    }

    public int[] getEnhancedReplyCode() {
        String reply = getReplyString().substring(4);
        String[] parts = reply.substring(0, reply.indexOf(32)).split("\\.");
        int[] res = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            res[i] = Integer.parseInt(parts[i]);
        }
        return res;
    }

    public boolean auth(AUTH_METHOD method, String username, String password) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        if (!SMTPReply.isPositiveIntermediate(sendCommand(14, AUTH_METHOD.getAuthName(method)))) {
            return false;
        }
        if (method.equals(AUTH_METHOD.PLAIN)) {
            return SMTPReply.isPositiveCompletion(sendCommand(new String(Base64.encodeBase64(("\u0000" + username + "\u0000" + password).getBytes()))));
        }
        if (method.equals(AUTH_METHOD.CRAM_MD5)) {
            byte[] serverChallenge = Base64.decodeBase64(getReplyString().substring(4).trim());
            Mac hmac_md5 = Mac.getInstance("HmacMD5");
            hmac_md5.init(new SecretKeySpec(password.getBytes(), "HmacMD5"));
            byte[] hmacResult = _convertToHexString(hmac_md5.doFinal(serverChallenge)).getBytes();
            byte[] usernameBytes = username.getBytes();
            byte[] toEncode = new byte[usernameBytes.length + 1 + hmacResult.length];
            System.arraycopy(usernameBytes, 0, toEncode, 0, usernameBytes.length);
            toEncode[usernameBytes.length] = 32;
            System.arraycopy(hmacResult, 0, toEncode, usernameBytes.length + 1, hmacResult.length);
            return SMTPReply.isPositiveCompletion(sendCommand(new String(Base64.encodeBase64(toEncode))));
        }
        if (method.equals(AUTH_METHOD.LOGIN) && SMTPReply.isPositiveIntermediate(sendCommand(new String(Base64.encodeBase64(username.getBytes()))))) {
            return SMTPReply.isPositiveCompletion(sendCommand(new String(Base64.encodeBase64(password.getBytes()))));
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
        PLAIN,
        CRAM_MD5,
        LOGIN;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static AUTH_METHOD[] valuesCustom() {
            AUTH_METHOD[] auth_methodArrValuesCustom = values();
            int length = auth_methodArrValuesCustom.length;
            AUTH_METHOD[] auth_methodArr = new AUTH_METHOD[length];
            System.arraycopy(auth_methodArrValuesCustom, 0, auth_methodArr, 0, length);
            return auth_methodArr;
        }

        public static final String getAuthName(AUTH_METHOD method) {
            if (method.equals(PLAIN)) {
                return "PLAIN";
            }
            if (method.equals(CRAM_MD5)) {
                return "CRAM-MD5";
            }
            if (method.equals(LOGIN)) {
                return "LOGIN";
            }
            return null;
        }
    }

    public void execTLS() throws IOException {
        if (!SMTPReply.isPositiveCompletion(sendCommand("STARTTLS"))) {
            throw new SSLException(getReplyString());
        }
        performSSLNegotiation();
    }

    private void performSSLNegotiation() throws IOException {
        SSLContext context = SSLContextUtils.createSSLContext("TLS", (KeyManager) null, (TrustManager) null);
        SSLSocketFactory ssf = context.getSocketFactory();
        String ip = getRemoteAddress().getHostAddress();
        int port = getRemotePort();
        this._socket_.setSoTimeout(60000);
        SSLSocket socket = (SSLSocket) ssf.createSocket(this._socket_, ip, port, true);
        socket.setEnableSessionCreation(true);
        socket.setUseClientMode(true);
        socket.startHandshake();
        socket.setSoTimeout(this._timeout_);
        this._socket_ = socket;
        this._input_ = socket.getInputStream();
        this._output_ = socket.getOutputStream();
        this._reader = new CRLFLineReader(new InputStreamReader(this._input_, this.encoding));
        this._writer = new BufferedWriter(new OutputStreamWriter(this._output_, this.encoding));
    }
}
