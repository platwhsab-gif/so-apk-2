package anywheresoftware.b4a.net;

import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.net.smtp.AuthenticatingSMTPClient;
import org.apache.commons.net.smtp.SMTPReply;
import org.apache.commons.net.smtp.SimpleSMTPHeader;
import org.apache.commons.net.util.Base64;
import org.apache.james.mime4j.codec.EncoderUtil;

@BA.ShortName("SMTP")
/* loaded from: classes.dex */
public class SMTPWrapper {
    private static int taskId;
    public String Sender;
    private ArrayList<String[]> attachments;
    private AuthenticatingSMTPClient.AUTH_METHOD autoMethod = AUTH_PLAIN;
    private List bcc;
    private String body;
    private List cc;
    private String eventName;
    private boolean html;
    private String password;
    private int port;
    private String server;
    private boolean startTLSMode;
    private String subject;
    private List to;
    private boolean useSSL;
    private String user;
    public static final AuthenticatingSMTPClient.AUTH_METHOD AUTH_PLAIN = AuthenticatingSMTPClient.AUTH_METHOD.PLAIN;
    public static final AuthenticatingSMTPClient.AUTH_METHOD AUTH_LOGIN = AuthenticatingSMTPClient.AUTH_METHOD.LOGIN;
    public static final AuthenticatingSMTPClient.AUTH_METHOD AUTH_CRAM_MD5 = AuthenticatingSMTPClient.AUTH_METHOD.CRAM_MD5;

    public void Initialize(String Server, int Port, String Username, String Password, String EventName) {
        this.user = Username;
        this.password = Password;
        this.server = Server;
        this.port = Port;
        this.eventName = EventName.toLowerCase(BA.cul);
        prepareForNewMessage();
        this.html = false;
        this.useSSL = false;
        this.Sender = Username;
    }

    private void prepareForNewMessage() {
        this.to = new List();
        this.to.Initialize();
        this.cc = new List();
        this.cc.Initialize();
        this.bcc = new List();
        this.bcc.Initialize();
        this.attachments = new ArrayList<>();
        this.body = "";
        this.subject = "";
    }

    public void setTo(List To) {
        this.to = To;
    }

    public List getTo() {
        return this.to;
    }

    public void setCC(List CC) {
        this.cc = CC;
    }

    public List getCC() {
        return this.cc;
    }

    public void setBCC(List BCC) {
        this.bcc = BCC;
    }

    public List getBCC() {
        return this.bcc;
    }

    public void setBody(String text) {
        this.body = text;
    }

    public String getBody() {
        return this.body;
    }

    public void setSubject(String text) {
        this.subject = text;
    }

    public String getSubject() {
        return this.subject;
    }

    public void setHtmlBody(boolean b) {
        this.html = b;
    }

    public boolean getHtmlBody() {
        return this.html;
    }

    public void setUseSSL(boolean b) {
        this.useSSL = b;
    }

    public boolean getUseSSL() {
        return this.useSSL;
    }

    public void setStartTLSMode(boolean b) {
        this.startTLSMode = b;
    }

    public boolean getStartTLSMode() {
        return this.startTLSMode;
    }

    public void setAuthMethod(AuthenticatingSMTPClient.AUTH_METHOD m) {
        this.autoMethod = m;
    }

    public AuthenticatingSMTPClient.AUTH_METHOD getAuthMethod() {
        return this.autoMethod;
    }

    public void AddAttachment(String Dir, String FileName) {
        this.attachments.add(new String[]{Dir, FileName});
    }

    public void Send(final BA ba) {
        if (this.to.getSize() == 0) {
            throw new RuntimeException("To must include at least one recipient.");
        }
        final List myTo = this.to;
        final List myCC = this.cc;
        final List myBCC = this.bcc;
        final ArrayList<String[]> myAttachments = this.attachments;
        final int task = taskId;
        taskId = task + 1;
        final String myBody = this.body;
        final String mySubject = this.subject;
        final boolean myHtml = this.html;
        prepareForNewMessage();
        Runnable r = new Runnable() { // from class: anywheresoftware.b4a.net.SMTPWrapper.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                AuthenticatingSMTPClient client;
                int reply;
                synchronized (SMTPWrapper.this) {
                    AuthenticatingSMTPClient client2 = null;
                    try {
                        try {
                            client = new AuthenticatingSMTPClient();
                            try {
                                if (SMTPWrapper.this.useSSL && !SMTPWrapper.this.startTLSMode) {
                                    client.setSSL();
                                }
                                client.setDefaultTimeout(60000);
                                client.connect(SMTPWrapper.this.server, SMTPWrapper.this.port);
                                client.setSoTimeout(60000);
                                reply = client.getReplyCode();
                            } catch (Exception e) {
                                e = e;
                                client2 = client;
                                e.printStackTrace();
                                ba.setLastException(e);
                                if (client2 != null && client2.isConnected()) {
                                    try {
                                        client2.disconnect();
                                    } catch (IOException e2) {
                                    }
                                }
                                ba.raiseEventFromDifferentThread(null, SMTPWrapper.this, task, String.valueOf(SMTPWrapper.this.eventName) + "_messagesent", false, new Object[]{false});
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                        if (!SMTPReply.isPositiveCompletion(reply)) {
                            client.disconnect();
                            throw new IOException("SMTP server refused connection.");
                        }
                        client.ehlo(client.getLocalAddress().getHostAddress());
                        if (SMTPWrapper.this.startTLSMode) {
                            client.execTLS();
                        }
                        client.auth(SMTPWrapper.this.autoMethod, SMTPWrapper.this.user, SMTPWrapper.this.password);
                        client.setSender(SMTPWrapper.this.user);
                        String sub = EncoderUtil.hasToBeEncoded(mySubject, 0) ? EncoderUtil.encodeEncodedWord(mySubject, EncoderUtil.Usage.TEXT_TOKEN, 0, Charset.forName("UTF8"), EncoderUtil.Encoding.Q) : mySubject;
                        String encodedSender = SMTPWrapper.this.Sender;
                        SimpleSMTPHeader header = new SimpleSMTPHeader(encodedSender, sub);
                        if (myAttachments.size() == 0) {
                            header.addHeaderField("Content-Type", "text/" + (myHtml ? "html" : "plain") + "; charset=\"utf-8\"");
                            header.addHeaderField("Content-Transfer-Encoding", "quoted-printable");
                        }
                        if (myAttachments.size() > 0) {
                            header.addHeaderField("Content-Type", "multipart/mixed; boundary=\"asdasdwdwqd__HV_qwdqwdddwq" + Common.QUOTE);
                        }
                        for (int i = 0; i < myTo.getSize(); i++) {
                            String r2 = myTo.Get(i).toString();
                            client.addRecipient(r2);
                            header.addTo(r2);
                        }
                        for (int i2 = 0; i2 < myCC.getSize(); i2++) {
                            String r3 = myCC.Get(i2).toString();
                            client.addRecipient(r3);
                            header.addCC(r3);
                        }
                        for (int i3 = 0; i3 < myBCC.getSize(); i3++) {
                            String r4 = myBCC.Get(i3).toString();
                            client.addRecipient(r4);
                            header.addBCC(r4);
                        }
                        Writer w = client.sendMessageData();
                        if (w == null) {
                            throw new RuntimeException("Empty writer returned: " + client.getReplyString());
                        }
                        w.append((CharSequence) header.toString());
                        if (myAttachments.size() == 0) {
                            w.append((CharSequence) myBody);
                        } else {
                            w.append((CharSequence) ("--asdasdwdwqd__HV_qwdqwdddwq\r\n"));
                            w.append((CharSequence) "Content-Type: text/$TEXT$; charset=\"utf-8\"\r\n\r\n".replace("$TEXT$", myHtml ? "html" : "plain"));
                            header.addHeaderField("Content-Transfer-Encoding", "quoted-printable");
                            w.append((CharSequence) myBody);
                            Iterator it = myAttachments.iterator();
                            while (it.hasNext()) {
                                String[] s = (String[]) it.next();
                                w.append((CharSequence) "\r\n").append((CharSequence) "--").append((CharSequence) "asdasdwdwqd__HV_qwdqwdddwq").append((CharSequence) "\r\n");
                                w.append((CharSequence) "Content-Type: application/octet-stream\r\n");
                                w.append((CharSequence) "Content-Transfer-Encoding: base64\r\n");
                                w.append((CharSequence) ("Content-Disposition: attachment; filename=\"" + s[1] + "\"\r\n\r\n"));
                                File.InputStreamWrapper in = File.OpenInput(s[0], s[1]);
                                File.OutputStreamWrapper out = new File.OutputStreamWrapper();
                                out.InitializeToBytesArray(100);
                                File.Copy2(in.getObject(), out.getObject());
                                w.append((CharSequence) Base64.encodeBase64String(out.ToBytesArray()));
                                w.append((CharSequence) "\r\n");
                            }
                        }
                        w.close();
                        if (!client.completePendingCommand()) {
                            throw new RuntimeException("Error sending message: " + client.getReplyString());
                        }
                        client.quit();
                        client.disconnect();
                        ba.raiseEventFromDifferentThread(null, SMTPWrapper.this, task, String.valueOf(SMTPWrapper.this.eventName) + "_messagesent", false, new Object[]{true});
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        };
        BA.submitRunnable(r, this, task);
    }
}
