package j1;

import a1.h0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.q;
import j1.i;
import java.util.Arrays;
import java.util.List;
import p2.a0;
import v0.m2;
import v0.r1;
import x0.f0;

/* loaded from: classes.dex */
final class h extends i {

    /* renamed from: o, reason: collision with root package name */
    private static final byte[] f13453o = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: p, reason: collision with root package name */
    private static final byte[] f13454p = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: n, reason: collision with root package name */
    private boolean f13455n;

    h() {
    }

    private long n(byte[] bArr) {
        int i8 = bArr[0] & 255;
        int i9 = i8 & 3;
        int i10 = 2;
        if (i9 == 0) {
            i10 = 1;
        } else if (i9 != 1 && i9 != 2) {
            i10 = bArr[1] & 63;
        }
        int i11 = i8 >> 3;
        return i10 * (i11 >= 16 ? 2500 << r1 : i11 >= 12 ? 10000 << (r1 & 1) : (i11 & 3) == 3 ? 60000 : 10000 << r1);
    }

    private static boolean o(a0 a0Var, byte[] bArr) {
        if (a0Var.a() < bArr.length) {
            return false;
        }
        int iE = a0Var.e();
        byte[] bArr2 = new byte[bArr.length];
        a0Var.j(bArr2, 0, bArr.length);
        a0Var.O(iE);
        return Arrays.equals(bArr2, bArr);
    }

    public static boolean p(a0 a0Var) {
        return o(a0Var, f13453o);
    }

    @Override // j1.i
    protected long f(a0 a0Var) {
        return c(n(a0Var.d()));
    }

    @Override // j1.i
    protected boolean i(a0 a0Var, long j8, i.b bVar) throws m2 {
        r1.b bVarX;
        if (o(a0Var, f13453o)) {
            byte[] bArrCopyOf = Arrays.copyOf(a0Var.d(), a0Var.f());
            int iC = f0.c(bArrCopyOf);
            List<byte[]> listA = f0.a(bArrCopyOf);
            if (bVar.f13469a != null) {
                return true;
            }
            bVarX = new r1.b().e0("audio/opus").H(iC).f0(48000).T(listA);
        } else {
            byte[] bArr = f13454p;
            if (!o(a0Var, bArr)) {
                p2.a.h(bVar.f13469a);
                return false;
            }
            p2.a.h(bVar.f13469a);
            if (this.f13455n) {
                return true;
            }
            this.f13455n = true;
            a0Var.P(bArr.length);
            Metadata metadataC = h0.c(q.o(h0.j(a0Var, false, false).f147b));
            if (metadataC == null) {
                return true;
            }
            bVarX = bVar.f13469a.b().X(metadataC.b(bVar.f13469a.f17536p));
        }
        bVar.f13469a = bVarX.E();
        return true;
    }

    @Override // j1.i
    protected void l(boolean z8) {
        super.l(z8);
        if (z8) {
            this.f13455n = false;
        }
    }
}
