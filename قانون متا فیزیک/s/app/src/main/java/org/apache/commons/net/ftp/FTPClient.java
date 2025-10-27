package org.apache.commons.net.ftp;

import anywheresoftware.b4a.BA;
import com.bumptech.glide.load.Key;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ftp.parser.DefaultFTPFileEntryParserFactory;
import org.apache.commons.net.ftp.parser.FTPFileEntryParserFactory;
import org.apache.commons.net.ftp.parser.MLSxEntryParser;
import org.apache.commons.net.io.CRLFLineReader;
import org.apache.commons.net.io.CopyStreamAdapter;
import org.apache.commons.net.io.CopyStreamEvent;
import org.apache.commons.net.io.CopyStreamListener;
import org.apache.commons.net.io.FromNetASCIIInputStream;
import org.apache.commons.net.io.SocketInputStream;
import org.apache.commons.net.io.SocketOutputStream;
import org.apache.commons.net.io.ToNetASCIIOutputStream;
import org.apache.commons.net.io.Util;
import org.apache.commons.net.util.SSLContextUtils;

@BA.Hide
/* loaded from: classes.dex */
public class FTPClient extends FTP implements Configurable {
    public static final int ACTIVE_LOCAL_DATA_CONNECTION_MODE = 0;
    public static final int ACTIVE_REMOTE_DATA_CONNECTION_MODE = 1;
    public static final String FTP_SYSTEM_TYPE = "org.apache.commons.net.ftp.systemType";
    public static final int PASSIVE_LOCAL_DATA_CONNECTION_MODE = 2;
    public static final int PASSIVE_REMOTE_DATA_CONNECTION_MODE = 3;
    public static final String SYSTEM_TYPE_PROPERTIES = "/systemType.properties";
    private static final Pattern __PARMS_PAT = Pattern.compile("(\\d{1,3},\\d{1,3},\\d{1,3},\\d{1,3}),(\\d{1,3}),(\\d{1,3})");
    private InetAddress __activeExternalHost;
    private int __activeMaxPort;
    private int __activeMinPort;
    private int __bufferSize;
    private FTPClientConfig __configuration;
    private long __controlKeepAliveTimeout;
    private CopyStreamListener __copyStreamListener;
    private int __dataConnectionMode;
    private int __dataTimeout;
    private FTPFileEntryParser __entryParser;
    private String __entryParserKey;
    private HashMap<String, Set<String>> __featuresMap;
    private int __fileFormat;
    private int __fileStructure;
    private int __fileTransferMode;
    private int __fileType;
    private boolean __listHiddenFiles;
    private FTPFileEntryParserFactory __parserFactory;
    private String __passiveHost;
    private int __passivePort;
    private final Random __random;
    private boolean __remoteVerificationEnabled;
    private long __restartOffset;
    private String __systemName;
    private boolean __useEPSVwithIPv4;
    private int __controlKeepAliveReplyTimeout = 1000;
    private boolean __autodetectEncoding = false;

    private static class PropertiesSingleton {
        static final Properties PROPERTIES;

        private PropertiesSingleton() {
        }

        static {
            InputStream resourceAsStream = FTPClient.class.getResourceAsStream(FTPClient.SYSTEM_TYPE_PROPERTIES);
            Properties p = null;
            if (resourceAsStream != null) {
                p = new Properties();
                try {
                    p.load(resourceAsStream);
                    try {
                        resourceAsStream.close();
                    } catch (IOException e) {
                    }
                } catch (IOException e2) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException e3) {
                    }
                } catch (Throwable th) {
                    try {
                        resourceAsStream.close();
                    } catch (IOException e4) {
                    }
                    throw th;
                }
            }
            PROPERTIES = p;
        }
    }

    private static Properties getOverrideProperties() {
        return PropertiesSingleton.PROPERTIES;
    }

    public FTPClient() {
        __initDefaults();
        this.__dataTimeout = -1;
        this.__remoteVerificationEnabled = true;
        this.__parserFactory = new DefaultFTPFileEntryParserFactory();
        this.__configuration = null;
        this.__listHiddenFiles = false;
        this.__useEPSVwithIPv4 = false;
        this.__random = new Random();
    }

    private void __initDefaults() {
        this.__dataConnectionMode = 0;
        this.__passiveHost = null;
        this.__passivePort = -1;
        this.__activeExternalHost = null;
        this.__activeMinPort = 0;
        this.__activeMaxPort = 0;
        this.__fileType = 0;
        this.__fileStructure = 7;
        this.__fileFormat = 4;
        this.__fileTransferMode = 10;
        this.__restartOffset = 0L;
        this.__systemName = null;
        this.__entryParser = null;
        this.__entryParserKey = "";
        this.__bufferSize = 1024;
        this.__featuresMap = null;
    }

    private String __parsePathname(String reply) {
        int begin = reply.indexOf(34) + 1;
        int end = reply.indexOf(34, begin);
        return reply.substring(begin, end);
    }

    private void __parsePassiveModeReply(String reply) throws MalformedServerReplyException {
        Matcher m = __PARMS_PAT.matcher(reply);
        if (!m.find()) {
            throw new MalformedServerReplyException("Could not parse passive host information.\nServer Reply: " + reply);
        }
        this.__passiveHost = m.group(1).replace(',', '.');
        try {
            int oct1 = Integer.parseInt(m.group(2));
            int oct2 = Integer.parseInt(m.group(3));
            this.__passivePort = (oct1 << 8) | oct2;
            try {
                InetAddress host = InetAddress.getByName(this.__passiveHost);
                if (host.isSiteLocalAddress() && !getRemoteAddress().isSiteLocalAddress()) {
                    String hostAddress = getRemoteAddress().getHostAddress();
                    fireReplyReceived(0, "[Replacing site local address " + this.__passiveHost + " with " + hostAddress + "]\n");
                    this.__passiveHost = hostAddress;
                }
            } catch (UnknownHostException e) {
                throw new MalformedServerReplyException("Could not parse passive host information.\nServer Reply: " + reply);
            }
        } catch (NumberFormatException e2) {
            throw new MalformedServerReplyException("Could not parse passive port information.\nServer Reply: " + reply);
        }
    }

    private void __parseExtendedPassiveModeReply(String reply) throws MalformedServerReplyException {
        String reply2 = reply.substring(reply.indexOf(40) + 1, reply.indexOf(41)).trim();
        char delim1 = reply2.charAt(0);
        char delim2 = reply2.charAt(1);
        char delim3 = reply2.charAt(2);
        char delim4 = reply2.charAt(reply2.length() - 1);
        if (delim1 != delim2 || delim2 != delim3 || delim3 != delim4) {
            throw new MalformedServerReplyException("Could not parse extended passive host information.\nServer Reply: " + reply2);
        }
        try {
            int port = Integer.parseInt(reply2.substring(3, reply2.length() - 1));
            this.__passiveHost = getRemoteAddress().getHostAddress();
            this.__passivePort = port;
        } catch (NumberFormatException e) {
            throw new MalformedServerReplyException("Could not parse extended passive host information.\nServer Reply: " + reply2);
        }
    }

    private boolean __storeFile(int command, String remote, InputStream local) throws IOException {
        boolean zCompletePendingCommand = false;
        Socket socket = _openDataConnection_(command, remote);
        if (socket != null) {
            OutputStream output = new BufferedOutputStream(socket.getOutputStream(), getBufferSize());
            if (this.__fileType == 0) {
                output = new ToNetASCIIOutputStream(output);
            }
            CSL csl = null;
            if (this.__controlKeepAliveTimeout > 0) {
                csl = new CSL(this, this.__controlKeepAliveTimeout, this.__controlKeepAliveReplyTimeout);
            }
            try {
                Util.copyStream(local, output, getBufferSize(), -1L, __mergeListeners(csl), false);
                output.close();
                socket.close();
                zCompletePendingCommand = completePendingCommand();
                if (csl != null) {
                    csl.cleanUp();
                }
            } catch (IOException e) {
                Util.closeQuietly(socket);
                throw e;
            }
        }
        return zCompletePendingCommand;
    }

    private OutputStream __storeFileStream(int command, String remote) throws IOException {
        Socket socket = _openDataConnection_(command, remote);
        if (socket == null) {
            return null;
        }
        OutputStream output = socket.getOutputStream();
        if (this.__fileType == 0) {
            output = new ToNetASCIIOutputStream(new BufferedOutputStream(output, getBufferSize()));
        }
        return new SocketOutputStream(socket, output);
    }

    protected Socket _openDataConnection_(int command, String arg) throws IOException {
        Socket socket;
        if (this.__dataConnectionMode != 0 && this.__dataConnectionMode != 2) {
            return null;
        }
        boolean isInet6Address = getRemoteAddress() instanceof Inet6Address;
        if (this.__dataConnectionMode == 0) {
            ServerSocket server = this._serverSocketFactory_.createServerSocket(getActivePort(), 1, getHostAddress());
            if (isInet6Address) {
                if (!FTPReply.isPositiveCompletion(eprt(getHostAddress(), server.getLocalPort()))) {
                    server.close();
                    return null;
                }
            } else if (!FTPReply.isPositiveCompletion(port(getHostAddress(), server.getLocalPort()))) {
                server.close();
                return null;
            }
            if (this.__restartOffset > 0 && !restart(this.__restartOffset)) {
                server.close();
                return null;
            }
            if (!FTPReply.isPositivePreliminary(sendCommand(command, arg))) {
                server.close();
                return null;
            }
            if (this.__dataTimeout >= 0) {
                server.setSoTimeout(this.__dataTimeout);
            }
            try {
                socket = server.accept();
            } finally {
                server.close();
            }
        } else {
            boolean attemptEPSV = isUseEPSVwithIPv4() || isInet6Address;
            if (attemptEPSV && epsv() == 229) {
                __parseExtendedPassiveModeReply(this._replyLines.get(0));
            } else {
                if (isInet6Address || pasv() != 227) {
                    return null;
                }
                __parsePassiveModeReply(this._replyLines.get(0));
            }
            socket = this._socketFactory_.createSocket();
            socket.connect(new InetSocketAddress(this.__passiveHost, this.__passivePort), this.connectTimeout);
            if (this.__restartOffset > 0 && !restart(this.__restartOffset)) {
                socket.close();
                return null;
            }
            if (!FTPReply.isPositivePreliminary(sendCommand(command, arg))) {
                socket.close();
                return null;
            }
        }
        if (this.__remoteVerificationEnabled && !verifyRemote(socket)) {
            InetAddress host1 = socket.getInetAddress();
            InetAddress host2 = getRemoteAddress();
            socket.close();
            throw new IOException("Host attempting data connection " + host1.getHostAddress() + " is not same as server " + host2.getHostAddress());
        }
        if (this.__dataTimeout >= 0) {
            socket.setSoTimeout(this.__dataTimeout);
        }
        if (socket instanceof SSLSocket) {
            SSLSocket sslSocket = (SSLSocket) socket;
            sslSocket.setUseClientMode(true);
            sslSocket.setEnableSessionCreation(true);
            sslSocket.startHandshake();
            return socket;
        }
        return socket;
    }

    @Override // org.apache.commons.net.ftp.FTP, org.apache.commons.net.SocketClient
    protected void _connectAction_() throws IOException {
        super._connectAction_();
        __initDefaults();
        if (this.__autodetectEncoding) {
            ArrayList<String> oldReplyLines = new ArrayList<>(this._replyLines);
            int oldReplyCode = this._replyCode;
            if (hasFeature("UTF8") || hasFeature(Key.STRING_CHARSET_NAME)) {
                setControlEncoding(Key.STRING_CHARSET_NAME);
                this._controlInput_ = new CRLFLineReader(new InputStreamReader(this._input_, getControlEncoding()));
                this._controlOutput_ = new BufferedWriter(new OutputStreamWriter(this._output_, getControlEncoding()));
            }
            this._replyLines.clear();
            this._replyLines.addAll(oldReplyLines);
            this._replyCode = oldReplyCode;
        }
    }

    public void setDataTimeout(int timeout) {
        this.__dataTimeout = timeout;
    }

    public void setParserFactory(FTPFileEntryParserFactory parserFactory) {
        this.__parserFactory = parserFactory;
    }

    @Override // org.apache.commons.net.ftp.FTP, org.apache.commons.net.SocketClient
    public void disconnect() throws IOException {
        super.disconnect();
        __initDefaults();
    }

    public void setRemoteVerificationEnabled(boolean enable) {
        this.__remoteVerificationEnabled = enable;
    }

    public boolean isRemoteVerificationEnabled() {
        return this.__remoteVerificationEnabled;
    }

    public boolean login(String username, String password) throws IOException {
        user(username);
        if (FTPReply.isPositiveCompletion(this._replyCode)) {
            return true;
        }
        if (!FTPReply.isPositiveIntermediate(this._replyCode)) {
            return false;
        }
        return FTPReply.isPositiveCompletion(pass(password));
    }

    public boolean login(String username, String password, String account) throws IOException {
        user(username);
        if (FTPReply.isPositiveCompletion(this._replyCode)) {
            return true;
        }
        if (!FTPReply.isPositiveIntermediate(this._replyCode)) {
            return false;
        }
        pass(password);
        if (FTPReply.isPositiveCompletion(this._replyCode)) {
            return true;
        }
        if (FTPReply.isPositiveIntermediate(this._replyCode)) {
            return FTPReply.isPositiveCompletion(acct(account));
        }
        return false;
    }

    public boolean logout() throws IOException {
        return FTPReply.isPositiveCompletion(quit());
    }

    public boolean changeWorkingDirectory(String pathname) throws IOException {
        return FTPReply.isPositiveCompletion(cwd(pathname));
    }

    public boolean changeToParentDirectory() throws IOException {
        return FTPReply.isPositiveCompletion(cdup());
    }

    public boolean structureMount(String pathname) throws IOException {
        return FTPReply.isPositiveCompletion(smnt(pathname));
    }

    boolean reinitialize() throws IOException {
        rein();
        if (!FTPReply.isPositiveCompletion(this._replyCode) && (!FTPReply.isPositivePreliminary(this._replyCode) || !FTPReply.isPositiveCompletion(getReply()))) {
            return false;
        }
        __initDefaults();
        return true;
    }

    public void enterLocalActiveMode() {
        this.__dataConnectionMode = 0;
        this.__passiveHost = null;
        this.__passivePort = -1;
    }

    public void enterLocalPassiveMode() {
        this.__dataConnectionMode = 2;
        this.__passiveHost = null;
        this.__passivePort = -1;
    }

    public boolean enterRemoteActiveMode(InetAddress host, int port) throws IOException {
        if (!FTPReply.isPositiveCompletion(port(host, port))) {
            return false;
        }
        this.__dataConnectionMode = 1;
        this.__passiveHost = null;
        this.__passivePort = -1;
        return true;
    }

    public boolean enterRemotePassiveMode() throws IOException {
        if (pasv() != 227) {
            return false;
        }
        this.__dataConnectionMode = 3;
        __parsePassiveModeReply(this._replyLines.get(0));
        return true;
    }

    public String getPassiveHost() {
        return this.__passiveHost;
    }

    public int getPassivePort() {
        return this.__passivePort;
    }

    public int getDataConnectionMode() {
        return this.__dataConnectionMode;
    }

    private int getActivePort() {
        if (this.__activeMinPort > 0 && this.__activeMaxPort >= this.__activeMinPort) {
            if (this.__activeMaxPort == this.__activeMinPort) {
                return this.__activeMaxPort;
            }
            return this.__random.nextInt((this.__activeMaxPort - this.__activeMinPort) + 1) + this.__activeMinPort;
        }
        return 0;
    }

    private InetAddress getHostAddress() {
        return this.__activeExternalHost != null ? this.__activeExternalHost : getLocalAddress();
    }

    public void setActivePortRange(int minPort, int maxPort) {
        this.__activeMinPort = minPort;
        this.__activeMaxPort = maxPort;
    }

    public void setActiveExternalIPAddress(String ipAddress) throws UnknownHostException {
        this.__activeExternalHost = InetAddress.getByName(ipAddress);
    }

    public boolean setFileType(int fileType) throws IOException {
        if (!FTPReply.isPositiveCompletion(type(fileType))) {
            return false;
        }
        this.__fileType = fileType;
        this.__fileFormat = 4;
        return true;
    }

    public boolean setFileType(int fileType, int formatOrByteSize) throws IOException {
        if (!FTPReply.isPositiveCompletion(type(fileType, formatOrByteSize))) {
            return false;
        }
        this.__fileType = fileType;
        this.__fileFormat = formatOrByteSize;
        return true;
    }

    public boolean setFileStructure(int structure) throws IOException {
        if (!FTPReply.isPositiveCompletion(stru(structure))) {
            return false;
        }
        this.__fileStructure = structure;
        return true;
    }

    public boolean setFileTransferMode(int mode) throws IOException {
        if (!FTPReply.isPositiveCompletion(mode(mode))) {
            return false;
        }
        this.__fileTransferMode = mode;
        return true;
    }

    public boolean remoteRetrieve(String filename) throws IOException {
        if (this.__dataConnectionMode == 1 || this.__dataConnectionMode == 3) {
            return FTPReply.isPositivePreliminary(retr(filename));
        }
        return false;
    }

    public boolean remoteStore(String filename) throws IOException {
        if (this.__dataConnectionMode == 1 || this.__dataConnectionMode == 3) {
            return FTPReply.isPositivePreliminary(stor(filename));
        }
        return false;
    }

    public boolean remoteStoreUnique(String filename) throws IOException {
        if (this.__dataConnectionMode == 1 || this.__dataConnectionMode == 3) {
            return FTPReply.isPositivePreliminary(stou(filename));
        }
        return false;
    }

    public boolean remoteStoreUnique() throws IOException {
        if (this.__dataConnectionMode == 1 || this.__dataConnectionMode == 3) {
            return FTPReply.isPositivePreliminary(stou());
        }
        return false;
    }

    public boolean remoteAppend(String filename) throws IOException {
        if (this.__dataConnectionMode == 1 || this.__dataConnectionMode == 3) {
            return FTPReply.isPositivePreliminary(appe(filename));
        }
        return false;
    }

    public boolean completePendingCommand() throws IOException {
        return FTPReply.isPositiveCompletion(getReply());
    }

    public boolean retrieveFile(String remote, OutputStream local) throws IOException {
        boolean zCompletePendingCommand = false;
        Socket socket = _openDataConnection_(13, remote);
        if (socket != null) {
            InputStream input = new BufferedInputStream(socket.getInputStream(), getBufferSize());
            if (this.__fileType == 0) {
                input = new FromNetASCIIInputStream(input);
            }
            CSL csl = null;
            if (this.__controlKeepAliveTimeout > 0) {
                csl = new CSL(this, this.__controlKeepAliveTimeout, this.__controlKeepAliveReplyTimeout);
            }
            try {
                Util.copyStream(input, local, getBufferSize(), -1L, __mergeListeners(csl), false);
                Util.closeQuietly(socket);
                zCompletePendingCommand = completePendingCommand();
                if (csl != null) {
                    csl.cleanUp();
                }
            } catch (Throwable th) {
                Util.closeQuietly(socket);
                throw th;
            }
        }
        return zCompletePendingCommand;
    }

    public InputStream retrieveFileStream(String remote) throws IOException {
        Socket socket = _openDataConnection_(13, remote);
        if (socket == null) {
            return null;
        }
        InputStream input = socket.getInputStream();
        if (this.__fileType == 0) {
            input = new FromNetASCIIInputStream(new BufferedInputStream(input, getBufferSize()));
        }
        return new SocketInputStream(socket, input);
    }

    public boolean storeFile(String remote, InputStream local) throws IOException {
        return __storeFile(14, remote, local);
    }

    public OutputStream storeFileStream(String remote) throws IOException {
        return __storeFileStream(14, remote);
    }

    public boolean appendFile(String remote, InputStream local) throws IOException {
        return __storeFile(16, remote, local);
    }

    public OutputStream appendFileStream(String remote) throws IOException {
        return __storeFileStream(16, remote);
    }

    public boolean storeUniqueFile(String remote, InputStream local) throws IOException {
        return __storeFile(15, remote, local);
    }

    public OutputStream storeUniqueFileStream(String remote) throws IOException {
        return __storeFileStream(15, remote);
    }

    public boolean storeUniqueFile(InputStream local) throws IOException {
        return __storeFile(15, null, local);
    }

    public OutputStream storeUniqueFileStream() throws IOException {
        return __storeFileStream(15, null);
    }

    public boolean allocate(int bytes) throws IOException {
        return FTPReply.isPositiveCompletion(allo(bytes));
    }

    public boolean features() throws IOException {
        return FTPReply.isPositiveCompletion(feat());
    }

    public String[] featureValues(String feature) throws IOException {
        Set<String> entries;
        if (initFeatureMap() && (entries = this.__featuresMap.get(feature.toUpperCase(Locale.ENGLISH))) != null) {
            return (String[]) entries.toArray(new String[entries.size()]);
        }
        return null;
    }

    public String featureValue(String feature) throws IOException {
        String[] values = featureValues(feature);
        if (values != null) {
            return values[0];
        }
        return null;
    }

    public boolean hasFeature(String feature) throws IOException {
        if (initFeatureMap()) {
            return this.__featuresMap.containsKey(feature.toUpperCase(Locale.ENGLISH));
        }
        return false;
    }

    public boolean hasFeature(String feature, String value) throws IOException {
        Set<String> entries;
        if (initFeatureMap() && (entries = this.__featuresMap.get(feature.toUpperCase(Locale.ENGLISH))) != null) {
            return entries.contains(value);
        }
        return false;
    }

    private boolean initFeatureMap() throws IOException {
        String key;
        if (this.__featuresMap == null) {
            boolean success = FTPReply.isPositiveCompletion(feat());
            this.__featuresMap = new HashMap<>();
            if (!success) {
                return false;
            }
            for (String l : getReplyStrings()) {
                if (l.startsWith(" ")) {
                    String value = "";
                    int varsep = l.indexOf(32, 1);
                    if (varsep > 0) {
                        key = l.substring(1, varsep);
                        value = l.substring(varsep + 1);
                    } else {
                        key = l.substring(1);
                    }
                    String key2 = key.toUpperCase(Locale.ENGLISH);
                    Set<String> entries = this.__featuresMap.get(key2);
                    if (entries == null) {
                        entries = new HashSet<>();
                        this.__featuresMap.put(key2, entries);
                    }
                    entries.add(value);
                }
            }
        }
        return true;
    }

    public boolean allocate(int bytes, int recordSize) throws IOException {
        return FTPReply.isPositiveCompletion(allo(bytes, recordSize));
    }

    public boolean doCommand(String command, String params) throws IOException {
        return FTPReply.isPositiveCompletion(sendCommand(command, params));
    }

    public String[] doCommandAsStrings(String command, String params) throws IOException {
        boolean success = FTPReply.isPositiveCompletion(sendCommand(command, params));
        if (success) {
            return getReplyStrings();
        }
        return null;
    }

    public FTPFile mlistFile(String pathname) throws IOException {
        boolean success = FTPReply.isPositiveCompletion(sendCommand(39, pathname));
        if (!success) {
            return null;
        }
        String entry = getReplyStrings()[1].substring(1);
        return MLSxEntryParser.parseEntry(entry);
    }

    public FTPFile[] mlistDir() throws IOException {
        return mlistDir(null);
    }

    public FTPFile[] mlistDir(String pathname) throws IOException {
        FTPListParseEngine engine = initiateMListParsing(pathname);
        return engine.getFiles();
    }

    public FTPFile[] mlistDir(String pathname, FTPFileFilter filter) throws IOException {
        FTPListParseEngine engine = initiateMListParsing(pathname);
        return engine.getFiles(filter);
    }

    private boolean restart(long offset) throws IOException {
        this.__restartOffset = 0L;
        return FTPReply.isPositiveIntermediate(rest(Long.toString(offset)));
    }

    public void setRestartOffset(long offset) {
        if (offset >= 0) {
            this.__restartOffset = offset;
        }
    }

    public long getRestartOffset() {
        return this.__restartOffset;
    }

    public boolean rename(String from, String to) throws IOException {
        if (FTPReply.isPositiveIntermediate(rnfr(from))) {
            return FTPReply.isPositiveCompletion(rnto(to));
        }
        return false;
    }

    public boolean abort() throws IOException {
        return FTPReply.isPositiveCompletion(abor());
    }

    public boolean deleteFile(String pathname) throws IOException {
        return FTPReply.isPositiveCompletion(dele(pathname));
    }

    public boolean removeDirectory(String pathname) throws IOException {
        return FTPReply.isPositiveCompletion(rmd(pathname));
    }

    public boolean makeDirectory(String pathname) throws IOException {
        return FTPReply.isPositiveCompletion(mkd(pathname));
    }

    public String printWorkingDirectory() throws IOException {
        if (pwd() != 257) {
            return null;
        }
        return __parsePathname(this._replyLines.get(this._replyLines.size() - 1));
    }

    public boolean sendSiteCommand(String arguments) throws IOException {
        return FTPReply.isPositiveCompletion(site(arguments));
    }

    public String getSystemType() throws IOException {
        if (this.__systemName == null) {
            if (FTPReply.isPositiveCompletion(syst())) {
                this.__systemName = this._replyLines.get(this._replyLines.size() - 1).substring(4);
            } else {
                throw new IOException("Unable to determine system type - response: " + getReplyString());
            }
        }
        return this.__systemName;
    }

    public String listHelp() throws IOException {
        if (FTPReply.isPositiveCompletion(help())) {
            return getReplyString();
        }
        return null;
    }

    public String listHelp(String command) throws IOException {
        if (FTPReply.isPositiveCompletion(help(command))) {
            return getReplyString();
        }
        return null;
    }

    public boolean sendNoOp() throws IOException {
        return FTPReply.isPositiveCompletion(noop());
    }

    public String[] listNames(String pathname) throws IOException {
        Socket socket = _openDataConnection_(27, getListArguments(pathname));
        if (socket == null) {
            return null;
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream(), getControlEncoding()));
        ArrayList<String> results = new ArrayList<>();
        while (true) {
            String line = reader.readLine();
            if (line == null) {
                break;
            }
            results.add(line);
        }
        reader.close();
        socket.close();
        if (!completePendingCommand()) {
            return null;
        }
        String[] names = new String[results.size()];
        return (String[]) results.toArray(names);
    }

    public String[] listNames() throws IOException {
        return listNames(null);
    }

    public FTPFile[] listFiles(String pathname) throws IOException {
        FTPListParseEngine engine = initiateListParsing((String) null, pathname);
        return engine.getFiles();
    }

    public FTPFile[] listFiles() throws IOException {
        return listFiles(null);
    }

    public FTPFile[] listFiles(String pathname, FTPFileFilter filter) throws IOException {
        FTPListParseEngine engine = initiateListParsing((String) null, pathname);
        return engine.getFiles(filter);
    }

    public FTPFile[] listDirectories() throws IOException {
        return listDirectories(null);
    }

    public FTPFile[] listDirectories(String parent) throws IOException {
        return listFiles(parent, FTPFileFilters.DIRECTORIES);
    }

    public FTPListParseEngine initiateListParsing() throws IOException {
        return initiateListParsing(null);
    }

    public FTPListParseEngine initiateListParsing(String pathname) throws IOException {
        return initiateListParsing((String) null, pathname);
    }

    public FTPListParseEngine initiateListParsing(String parserKey, String pathname) throws IOException {
        String newType;
        if (this.__entryParser == null || !this.__entryParserKey.equals(parserKey)) {
            if (parserKey != null) {
                this.__entryParser = this.__parserFactory.createFileEntryParser(parserKey);
                this.__entryParserKey = parserKey;
            } else if (this.__configuration != null) {
                this.__entryParser = this.__parserFactory.createFileEntryParser(this.__configuration);
                this.__entryParserKey = this.__configuration.getServerSystemKey();
            } else {
                String systemType = System.getProperty(FTP_SYSTEM_TYPE);
                if (systemType == null) {
                    systemType = getSystemType();
                    Properties override = getOverrideProperties();
                    if (override != null && (newType = override.getProperty(systemType)) != null) {
                        systemType = newType;
                    }
                }
                this.__entryParser = this.__parserFactory.createFileEntryParser(systemType);
                this.__entryParserKey = systemType;
            }
        }
        return initiateListParsing(this.__entryParser, pathname);
    }

    private FTPListParseEngine initiateListParsing(FTPFileEntryParser parser, String pathname) throws IOException {
        FTPListParseEngine engine = new FTPListParseEngine(parser);
        Socket socket = _openDataConnection_(26, getListArguments(pathname));
        if (socket != null) {
            try {
                engine.readServerList(socket.getInputStream(), getControlEncoding());
                Util.closeQuietly(socket);
                completePendingCommand();
            } catch (Throwable th) {
                Util.closeQuietly(socket);
                throw th;
            }
        }
        return engine;
    }

    private FTPListParseEngine initiateMListParsing(String pathname) throws IOException {
        FTPListParseEngine engine = new FTPListParseEngine(MLSxEntryParser.getInstance());
        Socket socket = _openDataConnection_(38, pathname);
        if (socket != null) {
            try {
                engine.readServerList(socket.getInputStream(), getControlEncoding());
            } finally {
                Util.closeQuietly(socket);
                completePendingCommand();
            }
        }
        return engine;
    }

    protected String getListArguments(String pathname) {
        if (getListHiddenFiles()) {
            if (pathname != null) {
                StringBuilder sb = new StringBuilder(pathname.length() + 3);
                sb.append("-a ");
                sb.append(pathname);
                return sb.toString();
            }
            return "-a";
        }
        return pathname;
    }

    public String getStatus() throws IOException {
        if (FTPReply.isPositiveCompletion(stat())) {
            return getReplyString();
        }
        return null;
    }

    public String getStatus(String pathname) throws IOException {
        if (FTPReply.isPositiveCompletion(stat(pathname))) {
            return getReplyString();
        }
        return null;
    }

    public String getModificationTime(String pathname) throws IOException {
        if (FTPReply.isPositiveCompletion(mdtm(pathname))) {
            return getReplyString();
        }
        return null;
    }

    public boolean setModificationTime(String pathname, String timeval) throws IOException {
        return FTPReply.isPositiveCompletion(mfmt(pathname, timeval));
    }

    public void setBufferSize(int bufSize) {
        this.__bufferSize = bufSize;
    }

    public int getBufferSize() {
        return this.__bufferSize;
    }

    @Override // org.apache.commons.net.ftp.Configurable
    public void configure(FTPClientConfig config) {
        this.__configuration = config;
    }

    public void setListHiddenFiles(boolean listHiddenFiles) {
        this.__listHiddenFiles = listHiddenFiles;
    }

    public boolean getListHiddenFiles() {
        return this.__listHiddenFiles;
    }

    public boolean isUseEPSVwithIPv4() {
        return this.__useEPSVwithIPv4;
    }

    public void setUseEPSVwithIPv4(boolean selected) {
        this.__useEPSVwithIPv4 = selected;
    }

    public void setCopyStreamListener(CopyStreamListener listener) {
        this.__copyStreamListener = listener;
    }

    public CopyStreamListener getCopyStreamListener() {
        return this.__copyStreamListener;
    }

    public void setControlKeepAliveTimeout(long controlIdle) {
        this.__controlKeepAliveTimeout = 1000 * controlIdle;
    }

    public long getControlKeepAliveTimeout() {
        return this.__controlKeepAliveTimeout / 1000;
    }

    public void setControlKeepAliveReplyTimeout(int timeout) {
        this.__controlKeepAliveReplyTimeout = timeout;
    }

    public int getControlKeepAliveReplyTimeout() {
        return this.__controlKeepAliveReplyTimeout;
    }

    private static class CSL implements CopyStreamListener {
        private final int currentSoTimeout;
        private final long idle;
        private int notAcked;
        private final FTPClient parent;
        private long time = System.currentTimeMillis();

        CSL(FTPClient parent, long idleTime, int maxWait) throws SocketException {
            this.idle = idleTime;
            this.parent = parent;
            this.currentSoTimeout = parent.getSoTimeout();
            parent.setSoTimeout(maxWait);
        }

        @Override // org.apache.commons.net.io.CopyStreamListener
        public void bytesTransferred(CopyStreamEvent event) {
            bytesTransferred(event.getTotalBytesTransferred(), event.getBytesTransferred(), event.getStreamSize());
        }

        @Override // org.apache.commons.net.io.CopyStreamListener
        public void bytesTransferred(long totalBytesTransferred, int bytesTransferred, long streamSize) {
            long now = System.currentTimeMillis();
            if (now - this.time > this.idle) {
                try {
                    this.parent.__noop();
                } catch (SocketTimeoutException e) {
                    this.notAcked++;
                } catch (IOException e2) {
                }
                this.time = now;
            }
        }

        void cleanUp() throws IOException {
            while (true) {
                int i = this.notAcked;
                this.notAcked = i - 1;
                if (i > 0) {
                    this.parent.__getReplyNoReport();
                } else {
                    this.parent.setSoTimeout(this.currentSoTimeout);
                    return;
                }
            }
        }
    }

    private CopyStreamListener __mergeListeners(CopyStreamListener local) {
        if (local == null) {
            return this.__copyStreamListener;
        }
        if (this.__copyStreamListener != null) {
            CopyStreamAdapter merged = new CopyStreamAdapter();
            merged.addCopyStreamListener(local);
            merged.addCopyStreamListener(this.__copyStreamListener);
            return merged;
        }
        return local;
    }

    public void setAutodetectUTF8(boolean autodetect) {
        this.__autodetectEncoding = autodetect;
    }

    public boolean getAutodetectUTF8() {
        return this.__autodetectEncoding;
    }

    @Deprecated
    public String getSystemName() throws IOException {
        if (this.__systemName == null && FTPReply.isPositiveCompletion(syst())) {
            this.__systemName = this._replyLines.get(this._replyLines.size() - 1).substring(4);
        }
        return this.__systemName;
    }

    public void mySslNegotiation(TrustManager[] custom) throws IOException {
        SSLContext context = SSLContextUtils.createSSLContext("TLS", (KeyManager[]) null, custom);
        SSLSocketFactory ssf = context.getSocketFactory();
        String ip = this._socket_.getInetAddress().getHostAddress();
        int port = this._socket_.getPort();
        SSLSocket socket = (SSLSocket) ssf.createSocket(this._socket_, ip, port, false);
        socket.setEnableSessionCreation(true);
        socket.setUseClientMode(true);
        socket.startHandshake();
        this._socket_ = socket;
        this._controlInput_ = new BufferedReader(new InputStreamReader(socket.getInputStream(), getControlEncoding()));
        this._controlOutput_ = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream(), getControlEncoding()));
        setSocketFactory(new FTPSSocketFactory(context));
        setServerSocketFactory(new FTPSServerSocketFactory(context));
    }
}
