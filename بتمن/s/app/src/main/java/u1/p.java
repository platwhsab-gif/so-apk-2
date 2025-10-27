package u1;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class p implements o2.l {

    /* renamed from: a, reason: collision with root package name */
    private final o2.l f16937a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16938b;

    /* renamed from: c, reason: collision with root package name */
    private final a f16939c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f16940d;

    /* renamed from: e, reason: collision with root package name */
    private int f16941e;

    public interface a {
        void b(p2.a0 a0Var);
    }

    public p(o2.l lVar, int i8, a aVar) {
        p2.a.a(i8 > 0);
        this.f16937a = lVar;
        this.f16938b = i8;
        this.f16939c = aVar;
        this.f16940d = new byte[1];
        this.f16941e = i8;
    }

    private boolean o() throws IOException {
        if (this.f16937a.read(this.f16940d, 0, 1) == -1) {
            return false;
        }
        int i8 = (this.f16940d[0] & 255) << 4;
        if (i8 == 0) {
            return true;
        }
        byte[] bArr = new byte[i8];
        int i9 = i8;
        int i10 = 0;
        while (i9 > 0) {
            int i11 = this.f16937a.read(bArr, i10, i9);
            if (i11 == -1) {
                return false;
            }
            i10 += i11;
            i9 -= i11;
        }
        while (i8 > 0 && bArr[i8 - 1] == 0) {
            i8--;
        }
        if (i8 > 0) {
            this.f16939c.b(new p2.a0(bArr, i8));
        }
        return true;
    }

    @Override // o2.l
    public Uri U0() {
        return this.f16937a.U0();
    }

    @Override // o2.l
    public void c(o2.q0 q0Var) {
        p2.a.e(q0Var);
        this.f16937a.c(q0Var);
    }

    @Override // o2.l
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // o2.l
    public Map<String, List<String>> i() {
        return this.f16937a.i();
    }

    @Override // o2.l
    public long j(o2.p pVar) {
        throw new UnsupportedOperationException();
    }

    @Override // o2.i
    public int read(byte[] bArr, int i8, int i9) throws IOException {
        if (this.f16941e == 0) {
            if (!o()) {
                return -1;
            }
            this.f16941e = this.f16938b;
        }
        int i10 = this.f16937a.read(bArr, i8, Math.min(this.f16941e, i9));
        if (i10 != -1) {
            this.f16941e -= i10;
        }
        return i10;
    }
}
