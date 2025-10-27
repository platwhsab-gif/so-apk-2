package org.apache.commons.net.io;

import anywheresoftware.b4a.BA;
import java.io.IOException;

@BA.Hide
/* loaded from: classes.dex */
public class CopyStreamException extends IOException {
    private static final long serialVersionUID = -2602899129433221532L;
    private final IOException ioException;
    private final long totalBytesTransferred;

    public CopyStreamException(String message, long bytesTransferred, IOException exception) {
        super(message);
        this.totalBytesTransferred = bytesTransferred;
        this.ioException = exception;
    }

    public long getTotalBytesTransferred() {
        return this.totalBytesTransferred;
    }

    public IOException getIOException() {
        return this.ioException;
    }
}
