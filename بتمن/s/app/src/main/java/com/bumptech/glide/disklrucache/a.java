package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* loaded from: classes.dex */
class a implements Closeable {

    /* renamed from: g, reason: collision with root package name */
    private final InputStream f3302g;

    /* renamed from: h, reason: collision with root package name */
    private final Charset f3303h;

    /* renamed from: i, reason: collision with root package name */
    private byte[] f3304i;

    /* renamed from: j, reason: collision with root package name */
    private int f3305j;

    /* renamed from: k, reason: collision with root package name */
    private int f3306k;

    /* renamed from: com.bumptech.glide.disklrucache.a$a, reason: collision with other inner class name */
    class C0054a extends ByteArrayOutputStream {
        C0054a(int i8) {
            super(i8);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int i8 = ((ByteArrayOutputStream) this).count;
            if (i8 > 0 && ((ByteArrayOutputStream) this).buf[i8 - 1] == 13) {
                i8--;
            }
            try {
                return new String(((ByteArrayOutputStream) this).buf, 0, i8, a.this.f3303h.name());
            } catch (UnsupportedEncodingException e8) {
                throw new AssertionError(e8);
            }
        }
    }

    public a(InputStream inputStream, int i8, Charset charset) {
        if (inputStream == null || charset == null) {
            throw null;
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("capacity <= 0");
        }
        if (!charset.equals(b.f3308a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.f3302g = inputStream;
        this.f3303h = charset;
        this.f3304i = new byte[i8];
    }

    public a(InputStream inputStream, Charset charset) {
        this(inputStream, 8192, charset);
    }

    private void b() throws IOException {
        InputStream inputStream = this.f3302g;
        byte[] bArr = this.f3304i;
        int i8 = inputStream.read(bArr, 0, bArr.length);
        if (i8 == -1) {
            throw new EOFException();
        }
        this.f3305j = 0;
        this.f3306k = i8;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        synchronized (this.f3302g) {
            if (this.f3304i != null) {
                this.f3304i = null;
                this.f3302g.close();
            }
        }
    }

    public boolean e() {
        return this.f3306k == -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f() throws java.io.IOException {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.f3302g
            monitor-enter(r0)
            byte[] r1 = r7.f3304i     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L7f
            int r1 = r7.f3305j     // Catch: java.lang.Throwable -> L87
            int r2 = r7.f3306k     // Catch: java.lang.Throwable -> L87
            if (r1 < r2) goto L10
            r7.b()     // Catch: java.lang.Throwable -> L87
        L10:
            int r1 = r7.f3305j     // Catch: java.lang.Throwable -> L87
        L12:
            int r2 = r7.f3306k     // Catch: java.lang.Throwable -> L87
            r3 = 10
            if (r1 == r2) goto L41
            byte[] r2 = r7.f3304i     // Catch: java.lang.Throwable -> L87
            r4 = r2[r1]     // Catch: java.lang.Throwable -> L87
            if (r4 != r3) goto L3e
            int r3 = r7.f3305j     // Catch: java.lang.Throwable -> L87
            if (r1 == r3) goto L2b
            int r4 = r1 + (-1)
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L87
            r6 = 13
            if (r5 != r6) goto L2b
            goto L2c
        L2b:
            r4 = r1
        L2c:
            java.lang.String r5 = new java.lang.String     // Catch: java.lang.Throwable -> L87
            int r4 = r4 - r3
            java.nio.charset.Charset r6 = r7.f3303h     // Catch: java.lang.Throwable -> L87
            java.lang.String r6 = r6.name()     // Catch: java.lang.Throwable -> L87
            r5.<init>(r2, r3, r4, r6)     // Catch: java.lang.Throwable -> L87
            int r1 = r1 + 1
            r7.f3305j = r1     // Catch: java.lang.Throwable -> L87
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L87
            return r5
        L3e:
            int r1 = r1 + 1
            goto L12
        L41:
            com.bumptech.glide.disklrucache.a$a r1 = new com.bumptech.glide.disklrucache.a$a     // Catch: java.lang.Throwable -> L87
            int r2 = r7.f3306k     // Catch: java.lang.Throwable -> L87
            int r4 = r7.f3305j     // Catch: java.lang.Throwable -> L87
            int r2 = r2 - r4
            int r2 = r2 + 80
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L87
        L4d:
            byte[] r2 = r7.f3304i     // Catch: java.lang.Throwable -> L87
            int r4 = r7.f3305j     // Catch: java.lang.Throwable -> L87
            int r5 = r7.f3306k     // Catch: java.lang.Throwable -> L87
            int r5 = r5 - r4
            r1.write(r2, r4, r5)     // Catch: java.lang.Throwable -> L87
            r2 = -1
            r7.f3306k = r2     // Catch: java.lang.Throwable -> L87
            r7.b()     // Catch: java.lang.Throwable -> L87
            int r2 = r7.f3305j     // Catch: java.lang.Throwable -> L87
        L5f:
            int r4 = r7.f3306k     // Catch: java.lang.Throwable -> L87
            if (r2 == r4) goto L4d
            byte[] r4 = r7.f3304i     // Catch: java.lang.Throwable -> L87
            r5 = r4[r2]     // Catch: java.lang.Throwable -> L87
            if (r5 != r3) goto L7c
            int r3 = r7.f3305j     // Catch: java.lang.Throwable -> L87
            if (r2 == r3) goto L72
            int r5 = r2 - r3
            r1.write(r4, r3, r5)     // Catch: java.lang.Throwable -> L87
        L72:
            int r2 = r2 + 1
            r7.f3305j = r2     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L87
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L87
            return r1
        L7c:
            int r2 = r2 + 1
            goto L5f
        L7f:
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "LineReader is closed"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L87
            throw r1     // Catch: java.lang.Throwable -> L87
        L87:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L87
            goto L8b
        L8a:
            throw r1
        L8b:
            goto L8a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.disklrucache.a.f():java.lang.String");
    }
}
