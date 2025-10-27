package h6;

import g6.n;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes.dex */
public class b implements g6.a {

    /* renamed from: a, reason: collision with root package name */
    private final a f12021a;

    /* renamed from: b, reason: collision with root package name */
    public File f12022b;

    /* renamed from: c, reason: collision with root package name */
    private RandomAccessFile f12023c;

    public b(File file, a aVar) throws n {
        File file2;
        try {
            if (aVar == null) {
                throw new NullPointerException();
            }
            this.f12021a = aVar;
            d.b(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + ".download");
            }
            this.f12022b = file2;
            this.f12023c = new RandomAccessFile(this.f12022b, zExists ? "r" : "rw");
        } catch (IOException e8) {
            throw new n("Error using file " + file + " as disc cache", e8);
        }
    }

    private boolean e(File file) {
        return file.getName().endsWith(".download");
    }

    @Override // g6.a
    public synchronized void a() {
        if (c()) {
            return;
        }
        close();
        File file = new File(this.f12022b.getParentFile(), this.f12022b.getName().substring(0, this.f12022b.getName().length() - 9));
        if (!file.exists() && !this.f12022b.renameTo(file)) {
            throw new n("Error renaming file " + this.f12022b + " to " + file + " for completion!");
        }
        this.f12022b = file;
        try {
            this.f12023c = new RandomAccessFile(this.f12022b, "r");
            this.f12021a.a(this.f12022b);
        } catch (IOException e8) {
            throw new n("Error opening " + this.f12022b + " as disc cache", e8);
        }
    }

    @Override // g6.a
    public synchronized long b() {
        try {
        } catch (IOException e8) {
            throw new n("Error reading length of file " + this.f12022b, e8);
        }
        return (int) this.f12023c.length();
    }

    @Override // g6.a
    public synchronized void c(byte[] bArr, int i8) {
        try {
            if (c()) {
                throw new n("Error append cache: cache file " + this.f12022b + " is completed!");
            }
            this.f12023c.seek(b());
            this.f12023c.write(bArr, 0, i8);
        } catch (IOException e8) {
            throw new n(String.format("Error writing %d bytes to %s from buffer with size %d", Integer.valueOf(i8), this.f12023c, Integer.valueOf(bArr.length)), e8);
        }
    }

    @Override // g6.a
    public synchronized boolean c() {
        return !e(this.f12022b);
    }

    @Override // g6.a
    public synchronized void close() {
        try {
            this.f12023c.close();
            this.f12021a.a(this.f12022b);
        } catch (IOException e8) {
            throw new n("Error closing file " + this.f12022b, e8);
        }
    }

    @Override // g6.a
    public synchronized int d(byte[] bArr, long j8, int i8) {
        try {
            this.f12023c.seek(j8);
        } catch (IOException e8) {
            throw new n(String.format("Error reading %d bytes with offset %d from file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i8), Long.valueOf(j8), Long.valueOf(b()), Integer.valueOf(bArr.length)), e8);
        }
        return this.f12023c.read(bArr, 0, i8);
    }
}
