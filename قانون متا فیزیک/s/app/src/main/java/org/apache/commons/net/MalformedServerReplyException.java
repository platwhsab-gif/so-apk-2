package org.apache.commons.net;

import anywheresoftware.b4a.BA;
import java.io.IOException;

@BA.Hide
/* loaded from: classes.dex */
public class MalformedServerReplyException extends IOException {
    private static final long serialVersionUID = 6006765264250543945L;

    public MalformedServerReplyException() {
    }

    public MalformedServerReplyException(String message) {
        super(message);
    }
}
