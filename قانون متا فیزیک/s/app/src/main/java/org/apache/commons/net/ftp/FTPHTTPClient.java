package org.apache.commons.net.ftp;

import anywheresoftware.b4a.BA;
import com.bumptech.glide.load.Key;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.net.util.Base64;

@BA.Hide
/* loaded from: classes.dex */
public class FTPHTTPClient extends FTPClient {
    private final byte[] CRLF;
    private final Base64 base64;
    private String host;
    private int port;
    private final String proxyHost;
    private final String proxyPassword;
    private final int proxyPort;
    private final String proxyUsername;

    public FTPHTTPClient(String proxyHost, int proxyPort, String proxyUser, String proxyPass) {
        this.base64 = new Base64();
        this.proxyHost = proxyHost;
        this.proxyPort = proxyPort;
        this.proxyUsername = proxyUser;
        this.proxyPassword = proxyPass;
        try {
            this.CRLF = "\r\n".getBytes(getControlEncoding());
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    public FTPHTTPClient(String proxyHost, int proxyPort) {
        this(proxyHost, proxyPort, null, null);
    }

    @Override // org.apache.commons.net.ftp.FTPClient
    protected Socket _openDataConnection_(int command, String arg) throws IOException {
        Socket socket = new Socket(this.host, this.port);
        InputStream is = socket.getInputStream();
        OutputStream os = socket.getOutputStream();
        tunnelHandshake(this.host, this.port, is, os);
        return socket;
    }

    @Override // org.apache.commons.net.SocketClient
    public void connect(String host, int port) throws IOException {
        this.host = host;
        this.port = port;
        this._socket_ = new Socket(this.proxyHost, this.proxyPort);
        this._input_ = this._socket_.getInputStream();
        this._output_ = this._socket_.getOutputStream();
        try {
            tunnelHandshake(host, port, this._input_, this._output_);
        } catch (Exception e) {
            IOException ioe = new IOException("Could not connect to " + host);
            ioe.initCause(e);
            throw ioe;
        }
    }

    private void tunnelHandshake(String host, int port, InputStream input, OutputStream output) throws IOException {
        String connectString = "CONNECT " + host + ":" + port + " HTTP/1.1";
        this._output_.write(connectString.getBytes(getControlEncoding()));
        this._output_.write(this.CRLF);
        if (this.proxyUsername != null && this.proxyPassword != null) {
            String header = "Proxy-Authorization: Basic " + this.base64.encode(String.valueOf(this.proxyUsername) + ":" + this.proxyPassword) + "\r\n";
            this._output_.write(header.getBytes(Key.STRING_CHARSET_NAME));
            this._output_.write(this.CRLF);
            List<String> response = new ArrayList<>();
            BufferedReader reader = new BufferedReader(new InputStreamReader(this._input_));
            for (String line = reader.readLine(); line != null && line.length() > 0; line = reader.readLine()) {
                response.add(line);
            }
            int size = response.size();
            if (size == 0) {
                throw new IOException("No response from proxy");
            }
            String resp = response.get(0);
            if (resp.startsWith("HTTP/") && resp.length() >= 12) {
                String code = resp.substring(9, 12);
                if (!"200".equals(code)) {
                    StringBuilder msg = new StringBuilder();
                    msg.append("HTTPTunnelConnector: connection failed\r\n");
                    msg.append("Response received from the proxy:\r\n");
                    for (String line2 : response) {
                        msg.append(line2);
                        msg.append("\r\n");
                    }
                    throw new IOException(msg.toString());
                }
                return;
            }
            throw new IOException("Invalid response from proxy: " + resp);
        }
    }
}
