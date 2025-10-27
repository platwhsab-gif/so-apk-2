package org.apache.commons.net.smtp;

/* loaded from: classes.dex */
public class SimpleSMTPHeader {
    private StringBuilder __bcc;
    private String __from;
    private String __subject;
    private StringBuilder __to = null;
    private StringBuilder __headerFields = new StringBuilder();
    private StringBuilder __cc = null;

    public SimpleSMTPHeader(String from, String subject) {
        this.__from = from;
        this.__subject = subject;
    }

    public void addHeaderField(String headerField, String value) {
        this.__headerFields.append(headerField);
        this.__headerFields.append(": ");
        this.__headerFields.append(value);
        this.__headerFields.append("\r\n");
    }

    public void addCC(String address) {
        if (this.__cc == null) {
            this.__cc = new StringBuilder();
        } else {
            this.__cc.append(", ");
        }
        this.__cc.append(address);
    }

    public void addBCC(String address) {
        if (this.__bcc == null) {
            this.__bcc = new StringBuilder();
        } else {
            this.__bcc.append(", ");
        }
        this.__bcc.append(address);
    }

    public void addTo(String address) {
        if (this.__to == null) {
            this.__to = new StringBuilder();
        } else {
            this.__to.append(", ");
        }
        this.__to.append(address);
    }

    public String toString() {
        StringBuilder header = new StringBuilder();
        if (this.__headerFields.length() > 0) {
            header.append(this.__headerFields.toString());
        }
        header.append("From: ");
        header.append(this.__from);
        if (this.__to != null) {
            header.append("\r\nTo: ");
            header.append(this.__to.toString());
        }
        if (this.__cc != null) {
            header.append("\r\nCc: ");
            header.append(this.__cc.toString());
        }
        if (this.__bcc != null) {
            header.append("\r\nBcc: ");
            header.append(this.__bcc.toString());
        }
        if (this.__subject != null) {
            header.append("\r\nSubject: ");
            header.append(this.__subject);
        }
        header.append("\r\n");
        header.append("\r\n");
        return header.toString();
    }
}
