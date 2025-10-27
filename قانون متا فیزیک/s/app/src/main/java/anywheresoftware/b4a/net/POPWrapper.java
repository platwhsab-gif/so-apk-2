package anywheresoftware.b4a.net;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.collections.Map;
import anywheresoftware.b4a.objects.streams.File;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.concurrent.locks.ReentrantLock;
import org.apache.commons.net.pop3.POP3Client;
import org.apache.commons.net.pop3.POP3MessageInfo;

@BA.ShortName("POP3")
/* loaded from: classes.dex */
public class POPWrapper implements BA.CheckForReinitialize {
    private static int taskId;
    private POP3Client client;
    private String eventName;
    private ReentrantLock lock = new ReentrantLock(true);
    private volatile int numberOfTasks;
    private String password;
    private int port;
    private String server;
    private boolean useSSL;
    private String user;

    public void Initialize(String Server, int Port, String Username, String Password, String EventName) {
        this.user = Username;
        this.password = Password;
        this.server = Server;
        this.port = Port;
        this.eventName = EventName.toLowerCase(BA.cul);
        this.numberOfTasks = 0;
        this.useSSL = false;
        this.client = new POP3Client();
    }

    @Override // anywheresoftware.b4a.BA.CheckForReinitialize
    public boolean IsInitialized() {
        return this.client != null;
    }

    public void setUseSSL(boolean b) {
        this.useSSL = b;
    }

    public boolean getUseSSL() {
        return this.useSSL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connectIfNeeded(BA ba) throws Exception {
        if (this.client == null) {
            throw new RuntimeException("POP3 should first be initialized.");
        }
        if (!this.client.isConnected()) {
            if (this.useSSL) {
                this.client.setSSL();
            }
            this.client.connect(this.server, this.port);
            if (!this.client.login(this.user, this.password)) {
                throw new RuntimeException("Error during login: " + this.client.getReplyString());
            }
        }
    }

    public void ListMessages(final BA ba) {
        final int myTask = taskId;
        taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable r = new Runnable() { // from class: anywheresoftware.b4a.net.POPWrapper.1
            @Override // java.lang.Runnable
            public void run() {
                POP3MessageInfo[] msgs;
                Map m = new Map();
                m.Initialize();
                POPWrapper.this.lock.lock();
                try {
                    try {
                        POPWrapper.this.connectIfNeeded(ba);
                        msgs = POPWrapper.this.client.listMessages();
                    } catch (Exception e) {
                        ba.setLastException(e);
                        ba.raiseEventFromDifferentThread(null, POPWrapper.this, myTask, String.valueOf(POPWrapper.this.eventName) + "_listcompleted", false, new Object[]{false, m});
                        try {
                            POPWrapper.this.CloseNow();
                        } catch (IOException e1) {
                            e1.printStackTrace();
                        }
                    }
                    if (msgs == null) {
                        throw new RuntimeException("Error listing messages: " + POPWrapper.this.client.getReplyString());
                    }
                    for (POP3MessageInfo msg : msgs) {
                        m.Put(Integer.valueOf(msg.number), Integer.valueOf(msg.size));
                    }
                    ba.raiseEventFromDifferentThread(null, POPWrapper.this, myTask, String.valueOf(POPWrapper.this.eventName) + "_listcompleted", false, new Object[]{true, m});
                } finally {
                    POPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(r, this, myTask);
    }

    public void Status(final BA ba) {
        final int myTask = taskId;
        taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable r = new Runnable() { // from class: anywheresoftware.b4a.net.POPWrapper.2
            @Override // java.lang.Runnable
            public void run() {
                POP3MessageInfo p;
                POPWrapper.this.lock.lock();
                try {
                    try {
                        POPWrapper.this.connectIfNeeded(ba);
                        p = POPWrapper.this.client.status();
                    } catch (Exception e) {
                        ba.setLastException(e);
                        ba.raiseEventFromDifferentThread(null, POPWrapper.this, myTask, String.valueOf(POPWrapper.this.eventName) + "_statuscompleted", false, new Object[]{false, 0, 0});
                        try {
                            POPWrapper.this.CloseNow();
                        } catch (IOException e1) {
                            e1.printStackTrace();
                        }
                    }
                    if (p != null) {
                        ba.raiseEventFromDifferentThread(null, POPWrapper.this, myTask, String.valueOf(POPWrapper.this.eventName) + "_statuscompleted", false, new Object[]{true, Integer.valueOf(p.number), Integer.valueOf(p.size)});
                        return;
                    }
                    throw new RuntimeException("Error g: " + POPWrapper.this.client.getReplyString());
                } finally {
                    POPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(r, this, myTask);
    }

    public void DownloadMessageTop(BA ba, int MessageId, int NumberOfLines, boolean Delete) {
        downloadMessage(ba, MessageId, Delete, NumberOfLines);
    }

    public void DownloadMessage(BA ba, int MessageId, boolean Delete) {
        downloadMessage(ba, MessageId, Delete, -1);
    }

    private void downloadMessage(final BA ba, final int MessageId, final boolean Delete, final int top) {
        final int myTask = taskId;
        taskId = myTask + 1;
        this.numberOfTasks++;
        Runnable r = new Runnable() { // from class: anywheresoftware.b4a.net.POPWrapper.3
            @Override // java.lang.Runnable
            public void run() {
                Reader reader;
                String msg;
                POPWrapper.this.lock.lock();
                try {
                    try {
                        POPWrapper.this.connectIfNeeded(ba);
                        if (top == -1) {
                            reader = POPWrapper.this.client.retrieveMessage(MessageId);
                            if (reader == null) {
                                throw new RuntimeException("Error retrieving message: " + POPWrapper.this.client.getReplyString());
                            }
                        } else {
                            reader = POPWrapper.this.client.retrieveMessageTop(MessageId, top);
                            if (reader == null) {
                                throw new RuntimeException("Error retrieving message: " + POPWrapper.this.client.getReplyString());
                            }
                        }
                        BufferedReader br = (BufferedReader) reader;
                        File.TextReaderWrapper t = new File.TextReaderWrapper();
                        t.setObject(br);
                        msg = t.ReadAll();
                    } catch (Exception e) {
                        e.printStackTrace();
                        ba.setLastException(e);
                        ba.raiseEventFromDifferentThread(null, POPWrapper.this, myTask, String.valueOf(POPWrapper.this.eventName) + "_downloadcompleted", false, new Object[]{false, Integer.valueOf(MessageId), ""});
                        try {
                            POPWrapper.this.CloseNow();
                        } catch (IOException e1) {
                            e1.printStackTrace();
                        }
                    }
                    if (!Delete || POPWrapper.this.client.deleteMessage(MessageId)) {
                        ba.raiseEventFromDifferentThread(null, POPWrapper.this, myTask, String.valueOf(POPWrapper.this.eventName) + "_downloadcompleted", false, new Object[]{true, Integer.valueOf(MessageId), msg});
                        return;
                    }
                    throw new RuntimeException("Error deleting message: " + POPWrapper.this.client.getReplyString());
                } finally {
                    POPWrapper.this.endOfTask();
                }
            }
        };
        BA.submitRunnable(r, this, myTask);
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
        int myTask = taskId;
        taskId = myTask + 1;
        if (this.client != null) {
            Runnable runnable = new Runnable() { // from class: anywheresoftware.b4a.net.POPWrapper.4
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (POPWrapper.this.client) {
                        while (POPWrapper.this.numberOfTasks > 0 && POPWrapper.this.client != null) {
                            try {
                                POPWrapper.this.client.wait();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                        try {
                            POPWrapper.this.CloseNow();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            };
            BA.submitRunnable(runnable, this, myTask);
        }
    }

    public synchronized void CloseNow() throws IOException {
        if (this.client != null) {
            if (this.client.isConnected()) {
                this.client.logout();
                this.client.disconnect();
            }
            synchronized (this.client) {
                this.client.notifyAll();
            }
            this.client = null;
        }
    }
}
