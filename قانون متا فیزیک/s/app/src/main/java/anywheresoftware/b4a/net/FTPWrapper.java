package anywheresoftware.b4a.net;

import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.concurrent.locks.ReentrantLock;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileFilters;
import org.apache.commons.net.ftp.FTPReply;
import org.apache.commons.net.io.CopyStreamEvent;
import org.apache.commons.net.io.CopyStreamListener;

@BA.Version(1.53f)
@BA.ShortName("FTP")
/* loaded from: classes.dex */
public class FTPWrapper implements BA.CheckForReinitialize {
    FTPClient client;
    private MyCopyListener downloadProgress;
    private String eventName;
    private String host;
    private volatile int numberOfTasks;
    private boolean passive;
    private String password;
    private int port;
    private int taskId;
    private TrustManager[] trustManager;
    private MyCopyListener uploadProgress;
    private boolean useSSL;
    private String user;
    private ReentrantLock lock = new ReentrantLock(true);
    private boolean useExplicitSSL = false;

    public static void LIBRARY_DOC() {
    }

    public void Initialize(BA ba, String EventName, String Host, int Port, String User, String Password) {
        this.client = new FTPClient();
        this.host = Host;
        this.port = Port;
        this.user = User;
        this.password = Password;
        this.eventName = EventName.toLowerCase(BA.cul);
        if (ba.subExists(String.valueOf(this.eventName) + "_downloadprogress")) {
            this.downloadProgress = new MyCopyListener(ba, "_downloadprogress");
        }
        if (ba.subExists(String.valueOf(this.eventName) + "_uploadprogress")) {
            this.uploadProgress = new MyCopyListener(ba, "_uploadprogress");
        }
        this.useSSL = false;
        this.useExplicitSSL = false;
        this.numberOfTasks = 0;
        this.passive = false;
    }

    public void SetCustomSSLTrustManager(Object TrustManager) {
        this.trustManager = (TrustManager[]) TrustManager;
    }

    @Override // anywheresoftware.b4a.BA.CheckForReinitialize
    public boolean IsInitialized() {
        return this.client != null;
    }

    public void setUseSSLExplicit(boolean b) {
        this.useExplicitSSL = b;
    }

    public boolean getUseSSLExplicit() {
        return this.useExplicitSSL;
    }

    public void setUseSSL(boolean b) {
        this.useSSL = b;
    }

    public boolean getUseSSL() {
        return this.useSSL;
    }

    public void setPassiveMode(boolean b) {
        this.passive = b;
    }

    public boolean getPassiveMode() {
        return this.passive;
    }

    public void DownloadFile(final BA ba, final String ServerFilePath, final boolean AsciiFile, final String DeviceFolder, final String DeviceFile) {
        final int myTask = this.taskId;
        this.taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                OutputStream out;
                FTPWrapper.this.lock.lock();
                boolean success = true;
                try {
                    try {
                        FTPWrapper.this.connectIfNeeded();
                        FTPWrapper.this.client.setFileType(AsciiFile ? 0 : 2);
                        if (FTPWrapper.this.downloadProgress != null) {
                            FTPWrapper.this.downloadProgress.serverPath = ServerFilePath;
                            FTPWrapper.this.client.setCopyStreamListener(FTPWrapper.this.downloadProgress);
                        } else {
                            FTPWrapper.this.client.setCopyStreamListener(null);
                        }
                        out = File.OpenOutput(DeviceFolder, DeviceFile, false).getObject();
                    } catch (Exception e) {
                        success = false;
                        ba.setLastException(e);
                    }
                    try {
                        if (!FTPWrapper.this.client.retrieveFile(ServerFilePath, out)) {
                            throw new RuntimeException("Error retrieving file.\n" + FTPWrapper.this.client.getReplyString());
                        }
                        if (FTPWrapper.this.client != null) {
                            ba.raiseEventFromDifferentThread(null, FTPWrapper.this, myTask, String.valueOf(FTPWrapper.this.eventName) + "_downloadcompleted", false, new Object[]{ServerFilePath, Boolean.valueOf(success)});
                        }
                    } finally {
                        out.close();
                    }
                } finally {
                    FTPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(runnable, this, myTask);
    }

    public void UploadFile(final BA ba, final String DeviceFolder, final String DeviceFile, final boolean AsciiFile, final String ServerFilePath) {
        final int myTask = this.taskId;
        this.taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.2
            @Override // java.lang.Runnable
            public void run() {
                InputStream in;
                FTPWrapper.this.lock.lock();
                boolean success = true;
                try {
                    try {
                        FTPWrapper.this.connectIfNeeded();
                        FTPWrapper.this.client.setFileType(AsciiFile ? 0 : 2);
                        if (FTPWrapper.this.uploadProgress != null) {
                            FTPWrapper.this.uploadProgress.serverPath = ServerFilePath;
                            FTPWrapper.this.client.setCopyStreamListener(FTPWrapper.this.uploadProgress);
                        } else {
                            FTPWrapper.this.client.setCopyStreamListener(null);
                        }
                        in = File.OpenInput(DeviceFolder, DeviceFile).getObject();
                    } catch (Exception e) {
                        e.printStackTrace();
                        success = false;
                        ba.setLastException(e);
                    }
                    try {
                        if (!FTPWrapper.this.client.storeFile(ServerFilePath, in)) {
                            throw new RuntimeException("Error uploading file.\n" + FTPWrapper.this.client.getReplyString());
                        }
                        if (FTPWrapper.this.client != null) {
                            ba.raiseEventFromDifferentThread(null, FTPWrapper.this, myTask, String.valueOf(FTPWrapper.this.eventName) + "_uploadcompleted", false, new Object[]{ServerFilePath, Boolean.valueOf(success)});
                        }
                    } finally {
                        in.close();
                    }
                } finally {
                    FTPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(runnable, this, myTask);
    }

    public void List(final BA ba, final String ServerPath) {
        final int myTask = this.taskId;
        this.taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.3
            @Override // java.lang.Runnable
            public void run() {
                FTPFileWrapper[] dirs;
                FTPFileWrapper[] files;
                int f1;
                int d1;
                FTPWrapper.this.lock.lock();
                boolean success = true;
                try {
                    try {
                        FTPWrapper.this.connectIfNeeded();
                        FTPFile[] all = FTPWrapper.this.client.listFiles(ServerPath, FTPFileFilters.NON_NULL);
                        int countFolders = 0;
                        for (FTPFile ff : all) {
                            if (ff.isDirectory()) {
                                countFolders++;
                            }
                        }
                        dirs = new FTPFileWrapper[countFolders];
                        files = new FTPFileWrapper[all.length - countFolders];
                        int i = 0;
                        int f12 = 0;
                        int d12 = 0;
                        while (i < all.length) {
                            FTPFileWrapper w = (FTPFileWrapper) AbsObjectWrapper.ConvertToWrapper(new FTPFileWrapper(), all[i]);
                            if (all[i].isDirectory()) {
                                d1 = d12 + 1;
                                dirs[d12] = w;
                                f1 = f12;
                            } else {
                                f1 = f12 + 1;
                                files[f12] = w;
                                d1 = d12;
                            }
                            i++;
                            f12 = f1;
                            d12 = d1;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        success = false;
                        ba.setLastException(e);
                        dirs = new FTPFileWrapper[0];
                        files = new FTPFileWrapper[0];
                    }
                    if (FTPWrapper.this.client != null) {
                        ba.raiseEventFromDifferentThread(null, FTPWrapper.this, myTask, String.valueOf(FTPWrapper.this.eventName) + "_listcompleted", false, new Object[]{ServerPath, Boolean.valueOf(success), dirs, files});
                    }
                } finally {
                    FTPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(runnable, this, myTask);
    }

    public void SendCommand(final BA ba, final String Command, final String Parameters) {
        final int myTask = this.taskId;
        this.taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.4
            @Override // java.lang.Runnable
            public void run() {
                boolean success;
                FTPWrapper.this.lock.lock();
                String replyString = "";
                int replyInt = 0;
                try {
                    try {
                        FTPWrapper.this.connectIfNeeded();
                        success = FTPWrapper.this.client.doCommand(Command, Parameters.length() != 0 ? Parameters : null);
                        replyString = FTPWrapper.this.client.getReplyString();
                        replyInt = FTPWrapper.this.client.getReplyCode();
                        if (!success) {
                            ba.setLastException(null);
                        }
                    } catch (Exception e) {
                        success = false;
                        ba.setLastException(e);
                    }
                    if (FTPWrapper.this.client != null) {
                        ba.raiseEventFromDifferentThread(null, FTPWrapper.this, myTask, String.valueOf(FTPWrapper.this.eventName) + "_commandcompleted", false, new Object[]{Command, Boolean.valueOf(success), Integer.valueOf(replyInt), replyString});
                    }
                } finally {
                    FTPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(runnable, this, myTask);
    }

    public void DeleteFile(final BA ba, final String ServerPath) {
        final int myTask = this.taskId;
        this.taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.5
            @Override // java.lang.Runnable
            public void run() {
                FTPWrapper.this.lock.lock();
                boolean success = true;
                try {
                    try {
                        FTPWrapper.this.connectIfNeeded();
                    } catch (Exception e) {
                        success = false;
                        ba.setLastException(e);
                    }
                    if (!FTPWrapper.this.client.deleteFile(ServerPath)) {
                        throw new RuntimeException("Error deleting file.\n" + FTPWrapper.this.client.getReplyString());
                    }
                    if (FTPWrapper.this.client != null) {
                        ba.raiseEventFromDifferentThread(null, FTPWrapper.this, myTask, String.valueOf(FTPWrapper.this.eventName) + "_deletecompleted", false, new Object[]{ServerPath, Boolean.valueOf(success)});
                    }
                    return;
                } finally {
                    FTPWrapper.this.endOfTask();
                }
                FTPWrapper.this.endOfTask();
            }
        };
        BA.submitRunnable(runnable, this, myTask);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void endOfTask() {
        this.lock.unlock();
        this.numberOfTasks--;
        if (this.client != null && this.numberOfTasks == 0) {
            synchronized (this.client) {
                this.client.notifyAll();
            }
        }
    }

    public void Close() {
        int myTask = this.taskId;
        this.taskId = myTask + 1;
        if (this.client != null) {
            Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.6
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (FTPWrapper.this.client) {
                        while (FTPWrapper.this.numberOfTasks > 0) {
                            try {
                                FTPWrapper.this.client.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        try {
                            FTPWrapper.this.CloseNow();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            };
            BA.submitRunnable(runnable, this, myTask);
        }
    }

    public void CloseNow() throws IOException {
        if (this.client != null) {
            final FTPClient c = this.client;
            this.client = null;
            BA.submitRunnable(new Runnable() { // from class: anywheresoftware.b4a.net.FTPWrapper.7
                @Override // java.lang.Runnable
                public void run() {
                    if (c.isConnected()) {
                        try {
                            c.disconnect();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }, null, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectIfNeeded() throws IOException {
        if (this.client == null) {
            throw new RuntimeException("FTP should first be initialized.");
        }
        if (!this.client.isConnected()) {
            if (this.useSSL && !this.useExplicitSSL) {
                this.client.setSSL();
            }
            this.client.connect(this.host, this.port);
            if (this.passive) {
                this.client.enterLocalPassiveMode();
            } else {
                this.client.enterLocalActiveMode();
            }
            if (this.useExplicitSSL) {
                if (!FTPReply.isPositiveCompletion(this.client.sendCommand("AUTH TLS"))) {
                    throw new RuntimeException("AUTH refused.\n" + this.client.getReplyString());
                }
                this.client.mySslNegotiation(this.trustManager);
                if (!this.client.login(this.user, this.password)) {
                    throw new RuntimeException(this.client.getReplyString());
                }
                if (!FTPReply.isPositiveCompletion(this.client.sendCommand("PBSZ 0"))) {
                    throw new RuntimeException(this.client.getReplyString());
                }
                if (!FTPReply.isPositiveCompletion(this.client.sendCommand("PROT P"))) {
                    throw new RuntimeException(this.client.getReplyString());
                }
                return;
            }
            if (!FTPReply.isPositiveCompletion(this.client.getReplyCode())) {
                throw new RuntimeException("Connection refused.\n" + this.client.getReplyString());
            }
            if (!this.client.login(this.user, this.password)) {
                throw new RuntimeException(this.client.getReplyString());
            }
        }
    }

    private class MyCopyListener implements CopyStreamListener {
        private final BA ba;
        private final String eventType;
        String serverPath;

        public MyCopyListener(BA ba, String eventType) {
            this.ba = ba;
            this.eventType = eventType;
        }

        @Override // org.apache.commons.net.io.CopyStreamListener
        public void bytesTransferred(CopyStreamEvent event) {
        }

        @Override // org.apache.commons.net.io.CopyStreamListener
        public void bytesTransferred(long totalBytesTransferred, int bytesTransferred, long streamSize) {
            if (FTPWrapper.this.client == null) {
                throw new RuntimeException("Client is null.");
            }
            this.ba.raiseEventFromDifferentThread(FTPWrapper.this, null, 0, String.valueOf(FTPWrapper.this.eventName) + this.eventType, false, new Object[]{this.serverPath, Long.valueOf(totalBytesTransferred), Long.valueOf(streamSize)});
        }
    }

    @BA.ShortName("FTPEntry")
    public static class FTPFileWrapper extends AbsObjectWrapper<FTPFile> {
        public String getName() {
            return getObject().getName();
        }

        public long getTimestamp() {
            return getObject().getTimestamp().getTimeInMillis();
        }

        public long getSize() {
            return getObject().getSize();
        }
    }

    @BA.ShortName("CustomTrustManager")
    public static class CustomTrustManager extends AbsObjectWrapper<TrustManager[]> {
        public void Initialize(String Dir, String FileName) throws Exception {
            CertificateFactory cf = CertificateFactory.getInstance("X.509");
            InputStream caInput = File.OpenInput(Dir, FileName).getObject();
            try {
                Certificate ca = cf.generateCertificate(caInput);
                BA.Log("certificate: ca=" + ((X509Certificate) ca).getSubjectDN());
                caInput.close();
                String keyStoreType = KeyStore.getDefaultType();
                KeyStore keyStore = KeyStore.getInstance(keyStoreType);
                keyStore.load(null, null);
                keyStore.setCertificateEntry("ca", ca);
                String tmfAlgorithm = TrustManagerFactory.getDefaultAlgorithm();
                TrustManagerFactory tmf = TrustManagerFactory.getInstance(tmfAlgorithm);
                tmf.init(keyStore);
                setObject(tmf.getTrustManagers());
            } catch (Throwable th) {
                caInput.close();
                throw th;
            }
        }

        public void InitializeAcceptAll() {
            setObject(new TrustManager[]{new X509TrustManager() { // from class: anywheresoftware.b4a.net.FTPWrapper.CustomTrustManager.1
                @Override // javax.net.ssl.X509TrustManager
                public void checkClientTrusted(X509Certificate[] cert, String authType) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public void checkServerTrusted(X509Certificate[] cert, String authType) throws CertificateException {
                }

                @Override // javax.net.ssl.X509TrustManager
                public X509Certificate[] getAcceptedIssuers() {
                    return null;
                }
            }});
        }
    }
}
