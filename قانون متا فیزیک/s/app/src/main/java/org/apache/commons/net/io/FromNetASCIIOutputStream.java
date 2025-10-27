package org.apache.commons.net.io;

import anywheresoftware.b4a.BA;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

@BA.Hide
/* loaded from: classes.dex */
public final class FromNetASCIIOutputStream extends FilterOutputStream {
    private boolean __lastWasCR;

    public FromNetASCIIOutputStream(OutputStream output) {
        super(output);
        this.__lastWasCR = false;
    }

    private void __write(int ch) throws IOException {
        switch (ch) {
            case 10:
                if (this.__lastWasCR) {
                    this.out.write(FromNetASCIIInputStream._lineSeparatorBytes);
                    this.__lastWasCR = false;
                    break;
                } else {
                    this.__lastWasCR = false;
                    this.out.write(10);
                    break;
                }
            case 11:
            case 12:
            default:
                if (this.__lastWasCR) {
                    this.out.write(13);
                    this.__lastWasCR = false;
                }
                this.out.write(ch);
                break;
            case 13:
                this.__lastWasCR = true;
                break;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(int ch) throws IOException {
        if (FromNetASCIIInputStream._noConversionRequired) {
            this.out.write(ch);
        } else {
            __write(ch);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] buffer) throws IOException {
        write(buffer, 0, buffer.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public synchronized void write(byte[] buffer, int offset, int length) throws IOException {
        if (FromNetASCIIInputStream._noConversionRequired) {
            this.out.write(buffer, offset, length);
        } else {
            while (true) {
                int length2 = length;
                int offset2 = offset;
                length = length2 - 1;
                if (length2 <= 0) {
                    break;
                }
                offset = offset2 + 1;
                __write(buffer[offset2]);
            }
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        if (!FromNetASCIIInputStream._noConversionRequired && this.__lastWasCR) {
            this.out.write(13);
        }
        super.close();
    }
}
