package org.apache.commons.net.ftp;

import anywheresoftware.b4a.BA;
import java.io.IOException;

@BA.Hide
/* loaded from: classes.dex */
public class FTPConnectionClosedException extends IOException {
    private static final long serialVersionUID = 3500547241659379952L;

    public FTPConnectionClosedException() {
    }

    public FTPConnectionClosedException(String message) {
        super(message);
    }
}
