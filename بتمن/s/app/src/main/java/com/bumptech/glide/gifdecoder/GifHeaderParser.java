package com.bumptech.glide.gifdecoder;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes.dex */
public class GifHeaderParser {

    /* renamed from: b, reason: collision with root package name */
    private ByteBuffer f3324b;

    /* renamed from: c, reason: collision with root package name */
    private GifHeader f3325c;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f3323a = new byte[256];

    /* renamed from: d, reason: collision with root package name */
    private int f3326d = 0;

    private boolean b() {
        return this.f3325c.f3311b != 0;
    }

    private int d() {
        try {
            return this.f3324b.get() & 255;
        } catch (Exception unused) {
            this.f3325c.f3311b = 1;
            return 0;
        }
    }

    private void e() {
        this.f3325c.f3313d.f3348a = n();
        this.f3325c.f3313d.f3349b = n();
        this.f3325c.f3313d.f3350c = n();
        this.f3325c.f3313d.f3351d = n();
        int iD = d();
        boolean z8 = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        a aVar = this.f3325c.f3313d;
        aVar.f3352e = (iD & 64) != 0;
        if (z8) {
            aVar.f3358k = g(iPow);
        } else {
            aVar.f3358k = null;
        }
        this.f3325c.f3313d.f3357j = this.f3324b.position();
        r();
        if (b()) {
            return;
        }
        GifHeader gifHeader = this.f3325c;
        gifHeader.f3312c++;
        gifHeader.f3314e.add(gifHeader.f3313d);
    }

    private void f() {
        int iD = d();
        this.f3326d = iD;
        if (iD <= 0) {
            return;
        }
        int i8 = 0;
        int i9 = 0;
        while (true) {
            try {
                i9 = this.f3326d;
                if (i8 >= i9) {
                    return;
                }
                i9 -= i8;
                this.f3324b.get(this.f3323a, i8, i9);
                i8 += i9;
            } catch (Exception e8) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i8 + " count: " + i9 + " blockSize: " + this.f3326d, e8);
                }
                this.f3325c.f3311b = 1;
                return;
            }
        }
    }

    private int[] g(int i8) {
        byte[] bArr = new byte[i8 * 3];
        int[] iArr = null;
        try {
            this.f3324b.get(bArr);
            iArr = new int[256];
            int i9 = 0;
            int i10 = 0;
            while (i9 < i8) {
                int i11 = i10 + 1;
                int i12 = i11 + 1;
                int i13 = i12 + 1;
                int i14 = i9 + 1;
                iArr[i9] = ((bArr[i10] & 255) << 16) | (-16777216) | ((bArr[i11] & 255) << 8) | (bArr[i12] & 255);
                i10 = i13;
                i9 = i14;
            }
        } catch (BufferUnderflowException e8) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e8);
            }
            this.f3325c.f3311b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i8) {
        boolean z8 = false;
        while (!z8 && !b() && this.f3325c.f3312c <= i8) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 != 1) {
                    if (iD2 == 249) {
                        this.f3325c.f3313d = new a();
                        j();
                    } else if (iD2 != 254 && iD2 == 255) {
                        f();
                        StringBuilder sb = new StringBuilder();
                        for (int i9 = 0; i9 < 11; i9++) {
                            sb.append((char) this.f3323a[i9]);
                        }
                        if (sb.toString().equals("NETSCAPE2.0")) {
                            m();
                        }
                    }
                }
                q();
            } else if (iD == 44) {
                GifHeader gifHeader = this.f3325c;
                if (gifHeader.f3313d == null) {
                    gifHeader.f3313d = new a();
                }
                e();
            } else if (iD != 59) {
                this.f3325c.f3311b = 1;
            } else {
                z8 = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        a aVar = this.f3325c.f3313d;
        int i8 = (iD & 28) >> 2;
        aVar.f3354g = i8;
        if (i8 == 0) {
            aVar.f3354g = 1;
        }
        aVar.f3353f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        a aVar2 = this.f3325c.f3313d;
        aVar2.f3356i = iN * 10;
        aVar2.f3355h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < 6; i8++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f3325c.f3311b = 1;
            return;
        }
        l();
        if (!this.f3325c.f3317h || b()) {
            return;
        }
        GifHeader gifHeader = this.f3325c;
        gifHeader.f3310a = g(gifHeader.f3318i);
        GifHeader gifHeader2 = this.f3325c;
        gifHeader2.f3321l = gifHeader2.f3310a[gifHeader2.f3319j];
    }

    private void l() {
        this.f3325c.f3315f = n();
        this.f3325c.f3316g = n();
        int iD = d();
        GifHeader gifHeader = this.f3325c;
        gifHeader.f3317h = (iD & 128) != 0;
        gifHeader.f3318i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f3325c.f3319j = d();
        this.f3325c.f3320k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f3323a;
            if (bArr[0] == 1) {
                this.f3325c.f3322m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f3326d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f3324b.getShort();
    }

    private void o() {
        this.f3324b = null;
        Arrays.fill(this.f3323a, (byte) 0);
        this.f3325c = new GifHeader();
        this.f3326d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f3324b.position(Math.min(this.f3324b.position() + iD, this.f3324b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f3324b = null;
        this.f3325c = null;
    }

    public GifHeader c() {
        if (this.f3324b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f3325c;
        }
        k();
        if (!b()) {
            h();
            GifHeader gifHeader = this.f3325c;
            if (gifHeader.f3312c < 0) {
                gifHeader.f3311b = 1;
            }
        }
        return this.f3325c;
    }

    public GifHeaderParser p(ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f3324b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f3324b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
