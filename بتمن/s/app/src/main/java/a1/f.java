package a1;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p2.m0;
import v0.o1;

/* loaded from: classes.dex */
public final class f implements m {

    /* renamed from: b, reason: collision with root package name */
    private final o2.i f122b;

    /* renamed from: c, reason: collision with root package name */
    private final long f123c;

    /* renamed from: d, reason: collision with root package name */
    private long f124d;

    /* renamed from: f, reason: collision with root package name */
    private int f126f;

    /* renamed from: g, reason: collision with root package name */
    private int f127g;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f125e = new byte[65536];

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f121a = new byte[4096];

    static {
        o1.a("goog.exo.extractor");
    }

    public f(o2.i iVar, long j8, long j9) {
        this.f122b = iVar;
        this.f124d = j8;
        this.f123c = j9;
    }

    private void o(int i8) {
        if (i8 != -1) {
            this.f124d += i8;
        }
    }

    private void p(int i8) {
        int i9 = this.f126f + i8;
        byte[] bArr = this.f125e;
        if (i9 > bArr.length) {
            this.f125e = Arrays.copyOf(this.f125e, m0.q(bArr.length * 2, 65536 + i9, i9 + 524288));
        }
    }

    private int q(byte[] bArr, int i8, int i9) {
        int i10 = this.f127g;
        if (i10 == 0) {
            return 0;
        }
        int iMin = Math.min(i10, i9);
        System.arraycopy(this.f125e, 0, bArr, i8, iMin);
        u(iMin);
        return iMin;
    }

    private int r(byte[] bArr, int i8, int i9, int i10, boolean z8) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i11 = this.f122b.read(bArr, i8 + i10, i9 - i10);
        if (i11 != -1) {
            return i10 + i11;
        }
        if (i10 == 0 && z8) {
            return -1;
        }
        throw new EOFException();
    }

    private int s(int i8) {
        int iMin = Math.min(this.f127g, i8);
        u(iMin);
        return iMin;
    }

    private void u(int i8) {
        int i9 = this.f127g - i8;
        this.f127g = i9;
        this.f126f = 0;
        byte[] bArr = this.f125e;
        byte[] bArr2 = i9 < bArr.length - 524288 ? new byte[65536 + i9] : bArr;
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        this.f125e = bArr2;
    }

    @Override // a1.m
    public long a() {
        return this.f123c;
    }

    @Override // a1.m
    public boolean b(byte[] bArr, int i8, int i9, boolean z8) throws IOException {
        int iQ = q(bArr, i8, i9);
        while (iQ < i9 && iQ != -1) {
            iQ = r(bArr, i8, i9, iQ, z8);
        }
        o(iQ);
        return iQ != -1;
    }

    @Override // a1.m
    public boolean d(byte[] bArr, int i8, int i9, boolean z8) throws IOException {
        if (!m(i9, z8)) {
            return false;
        }
        System.arraycopy(this.f125e, this.f126f - i9, bArr, i8, i9);
        return true;
    }

    @Override // a1.m
    public long e() {
        return this.f124d + this.f126f;
    }

    @Override // a1.m
    public void f(int i8) throws IOException {
        m(i8, false);
    }

    @Override // a1.m
    public int g(int i8) throws IOException {
        int iS = s(i8);
        if (iS == 0) {
            byte[] bArr = this.f121a;
            iS = r(bArr, 0, Math.min(i8, bArr.length), 0, true);
        }
        o(iS);
        return iS;
    }

    @Override // a1.m
    public long getPosition() {
        return this.f124d;
    }

    @Override // a1.m
    public int h(byte[] bArr, int i8, int i9) throws IOException {
        int iMin;
        p(i9);
        int i10 = this.f127g;
        int i11 = this.f126f;
        int i12 = i10 - i11;
        if (i12 == 0) {
            iMin = r(this.f125e, i11, i9, 0, true);
            if (iMin == -1) {
                return -1;
            }
            this.f127g += iMin;
        } else {
            iMin = Math.min(i9, i12);
        }
        System.arraycopy(this.f125e, this.f126f, bArr, i8, iMin);
        this.f126f += iMin;
        return iMin;
    }

    @Override // a1.m
    public void k() {
        this.f126f = 0;
    }

    @Override // a1.m
    public void l(int i8) throws IOException {
        t(i8, false);
    }

    @Override // a1.m
    public boolean m(int i8, boolean z8) throws IOException {
        p(i8);
        int iR = this.f127g - this.f126f;
        while (iR < i8) {
            iR = r(this.f125e, this.f126f, i8, iR, z8);
            if (iR == -1) {
                return false;
            }
            this.f127g = this.f126f + iR;
        }
        this.f126f += i8;
        return true;
    }

    @Override // a1.m
    public void n(byte[] bArr, int i8, int i9) throws IOException {
        d(bArr, i8, i9, false);
    }

    @Override // a1.m, o2.i
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        int iQ = q(bArr, i8, i9);
        if (iQ == 0) {
            iQ = r(bArr, i8, i9, 0, true);
        }
        o(iQ);
        return iQ;
    }

    @Override // a1.m
    public void readFully(byte[] bArr, int i8, int i9) throws IOException {
        b(bArr, i8, i9, false);
    }

    public boolean t(int i8, boolean z8) throws IOException {
        int iS = s(i8);
        while (iS < i8 && iS != -1) {
            iS = r(this.f121a, -iS, Math.min(i8, this.f121a.length + iS), iS, z8);
        }
        o(iS);
        return iS != -1;
    }
}
