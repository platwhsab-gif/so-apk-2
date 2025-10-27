package org.apache.commons.net.io;

import anywheresoftware.b4a.BA;
import java.io.IOException;
import java.io.Writer;

@BA.Hide
/* loaded from: classes.dex */
public final class DotTerminatedMessageWriter extends Writer {
    private static final int __LAST_WAS_CR_STATE = 1;
    private static final int __LAST_WAS_NL_STATE = 2;
    private static final int __NOTHING_SPECIAL_STATE = 0;
    private Writer __output;
    private int __state;

    public DotTerminatedMessageWriter(Writer output) {
        super(output);
        this.__output = output;
        this.__state = 0;
    }

    @Override // java.io.Writer
    public void write(int ch) throws IOException {
        synchronized (this.lock) {
            switch (ch) {
                case 10:
                    if (this.__state != 1) {
                        this.__output.write(13);
                    }
                    this.__output.write(10);
                    this.__state = 2;
                    return;
                case 13:
                    this.__state = 1;
                    this.__output.write(13);
                    return;
                case 46:
                    if (this.__state == 2) {
                        this.__output.write(46);
                        break;
                    }
                    break;
            }
            this.__state = 0;
            this.__output.write(ch);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:? -> B:11:0x0015). Please report as a decompilation issue!!! */
    @Override // java.io.Writer
    public void write(char[] buffer, int offset, int length) throws Throwable {
        synchronized (this.lock) {
            int length2 = length;
            int offset2 = offset;
            while (true) {
                int length3 = length2 - 1;
                if (length2 > 0) {
                    int offset3 = offset2 + 1;
                    try {
                        write(buffer[offset2]);
                        length2 = length3;
                        offset2 = offset3;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } else {
                    try {
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
            }
        }
    }

    @Override // java.io.Writer
    public void write(char[] buffer) throws Throwable {
        write(buffer, 0, buffer.length);
    }

    @Override // java.io.Writer
    public void write(String string) throws Throwable {
        write(string.toCharArray());
    }

    @Override // java.io.Writer
    public void write(String string, int offset, int length) throws Throwable {
        write(string.toCharArray(), offset, length);
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        synchronized (this.lock) {
            this.__output.flush();
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.lock) {
            if (this.__output != null) {
                if (this.__state == 1) {
                    this.__output.write(10);
                } else if (this.__state != 2) {
                    this.__output.write("\r\n");
                }
                this.__output.write(".\r\n");
                this.__output.flush();
                this.__output = null;
            }
        }
    }
}
