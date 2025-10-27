package g1;

import a1.m;
import java.io.IOException;
import java.util.ArrayDeque;
import v0.m2;

/* loaded from: classes.dex */
final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f11710a = new byte[8];

    /* renamed from: b, reason: collision with root package name */
    private final ArrayDeque<b> f11711b = new ArrayDeque<>();

    /* renamed from: c, reason: collision with root package name */
    private final g f11712c = new g();

    /* renamed from: d, reason: collision with root package name */
    private g1.b f11713d;

    /* renamed from: e, reason: collision with root package name */
    private int f11714e;

    /* renamed from: f, reason: collision with root package name */
    private int f11715f;

    /* renamed from: g, reason: collision with root package name */
    private long f11716g;

    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final int f11717a;

        /* renamed from: b, reason: collision with root package name */
        private final long f11718b;

        private b(int i8, long j8) {
            this.f11717a = i8;
            this.f11718b = j8;
        }
    }

    private long a(m mVar) throws IOException {
        mVar.k();
        while (true) {
            mVar.n(this.f11710a, 0, 4);
            int iC = g.c(this.f11710a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) g.a(this.f11710a, iC, false);
                if (this.f11713d.d(iA)) {
                    mVar.l(iC);
                    return iA;
                }
            }
            mVar.l(1);
        }
    }

    private double e(m mVar, int i8) throws IOException {
        return i8 == 4 ? Float.intBitsToFloat((int) r0) : Double.longBitsToDouble(f(mVar, i8));
    }

    private long f(m mVar, int i8) throws IOException {
        mVar.readFully(this.f11710a, 0, i8);
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            j8 = (j8 << 8) | (this.f11710a[i9] & 255);
        }
        return j8;
    }

    private static String g(m mVar, int i8) throws IOException {
        if (i8 == 0) {
            return "";
        }
        byte[] bArr = new byte[i8];
        mVar.readFully(bArr, 0, i8);
        while (i8 > 0 && bArr[i8 - 1] == 0) {
            i8--;
        }
        return new String(bArr, 0, i8);
    }

    @Override // g1.c
    public boolean b(m mVar) throws IOException {
        p2.a.h(this.f11713d);
        while (true) {
            b bVarPeek = this.f11711b.peek();
            if (bVarPeek != null && mVar.getPosition() >= bVarPeek.f11718b) {
                this.f11713d.a(this.f11711b.pop().f11717a);
                return true;
            }
            if (this.f11714e == 0) {
                long jD = this.f11712c.d(mVar, true, false, 4);
                if (jD == -2) {
                    jD = a(mVar);
                }
                if (jD == -1) {
                    return false;
                }
                this.f11715f = (int) jD;
                this.f11714e = 1;
            }
            if (this.f11714e == 1) {
                this.f11716g = this.f11712c.d(mVar, false, true, 8);
                this.f11714e = 2;
            }
            int iB = this.f11713d.b(this.f11715f);
            if (iB != 0) {
                if (iB == 1) {
                    long position = mVar.getPosition();
                    this.f11711b.push(new b(this.f11715f, this.f11716g + position));
                    this.f11713d.g(this.f11715f, position, this.f11716g);
                    this.f11714e = 0;
                    return true;
                }
                if (iB == 2) {
                    long j8 = this.f11716g;
                    if (j8 <= 8) {
                        this.f11713d.h(this.f11715f, f(mVar, (int) j8));
                        this.f11714e = 0;
                        return true;
                    }
                    throw m2.a("Invalid integer size: " + this.f11716g, null);
                }
                if (iB == 3) {
                    long j9 = this.f11716g;
                    if (j9 <= 2147483647L) {
                        this.f11713d.e(this.f11715f, g(mVar, (int) j9));
                        this.f11714e = 0;
                        return true;
                    }
                    throw m2.a("String element size: " + this.f11716g, null);
                }
                if (iB == 4) {
                    this.f11713d.c(this.f11715f, (int) this.f11716g, mVar);
                    this.f11714e = 0;
                    return true;
                }
                if (iB != 5) {
                    throw m2.a("Invalid element type " + iB, null);
                }
                long j10 = this.f11716g;
                if (j10 == 4 || j10 == 8) {
                    this.f11713d.f(this.f11715f, e(mVar, (int) j10));
                    this.f11714e = 0;
                    return true;
                }
                throw m2.a("Invalid float size: " + this.f11716g, null);
            }
            mVar.l((int) this.f11716g);
            this.f11714e = 0;
        }
    }

    @Override // g1.c
    public void c() {
        this.f11714e = 0;
        this.f11711b.clear();
        this.f11712c.e();
    }

    @Override // g1.c
    public void d(g1.b bVar) {
        this.f11713d = bVar;
    }
}
