package org.apache.commons.net.io;

import anywheresoftware.b4a.BA;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

@BA.Hide
/* loaded from: classes.dex */
public final class ToNetASCIIOutputStream extends FilterOutputStream {
    private boolean __lastWasCR;

    public ToNetASCIIOutputStream(OutputStream output) {
        super(output);
        this.__lastWasCR = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int ch) throws IOException {
        switch (ch) {
            case 10:
                if (!this.__lastWasCR) {
                    this.out.write(13);
                }
            case 11:
            case 12:
            default:
                this.__lastWasCR = false;
                this.out.write(ch);
                break;
            case 13:
                this.__lastWasCR = true;
                this.out.write(13);
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] buffer) throws IOException {
        write(buffer, 0, buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] buffer, int offset, int length) throws IOException {
        while (true) {
            int length2 = length;
            int offset2 = offset;
            length = length2 - 1;
            if (length2 > 0) {
                offset = offset2 + 1;
                write(buffer[offset2]);
            }
        }
    }
}
