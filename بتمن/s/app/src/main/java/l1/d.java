package l1;

import a1.m;
import android.util.Pair;
import java.io.IOException;
import p2.a0;
import p2.m0;
import p2.r;
import v0.m2;

/* loaded from: classes.dex */
final class d {

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f14251a;

        /* renamed from: b, reason: collision with root package name */
        public final long f14252b;

        private a(int i8, long j8) {
            this.f14251a = i8;
            this.f14252b = j8;
        }

        public static a a(m mVar, a0 a0Var) throws IOException {
            mVar.n(a0Var.d(), 0, 8);
            a0Var.O(0);
            return new a(a0Var.m(), a0Var.s());
        }
    }

    public static boolean a(m mVar) throws IOException {
        a0 a0Var = new a0(8);
        int i8 = a.a(mVar, a0Var).f14251a;
        if (i8 != 1380533830 && i8 != 1380333108) {
            return false;
        }
        mVar.n(a0Var.d(), 0, 4);
        a0Var.O(0);
        int iM = a0Var.m();
        if (iM == 1463899717) {
            return true;
        }
        r.c("WavHeaderReader", "Unsupported form type: " + iM);
        return false;
    }

    public static c b(m mVar) throws IOException {
        byte[] bArr;
        a0 a0Var = new a0(16);
        a aVarD = d(1718449184, mVar, a0Var);
        p2.a.f(aVarD.f14252b >= 16);
        mVar.n(a0Var.d(), 0, 16);
        a0Var.O(0);
        int iU = a0Var.u();
        int iU2 = a0Var.u();
        int iT = a0Var.t();
        int iT2 = a0Var.t();
        int iU3 = a0Var.u();
        int iU4 = a0Var.u();
        int i8 = ((int) aVarD.f14252b) - 16;
        if (i8 > 0) {
            byte[] bArr2 = new byte[i8];
            mVar.n(bArr2, 0, i8);
            bArr = bArr2;
        } else {
            bArr = m0.f15864f;
        }
        mVar.l((int) (mVar.e() - mVar.getPosition()));
        return new c(iU, iU2, iT, iT2, iU3, iU4, bArr);
    }

    public static long c(m mVar) throws IOException {
        a0 a0Var = new a0(8);
        a aVarA = a.a(mVar, a0Var);
        if (aVarA.f14251a != 1685272116) {
            mVar.k();
            return -1L;
        }
        mVar.f(8);
        a0Var.O(0);
        mVar.n(a0Var.d(), 0, 8);
        long jQ = a0Var.q();
        mVar.l(((int) aVarA.f14252b) + 8);
        return jQ;
    }

    private static a d(int i8, m mVar, a0 a0Var) throws IOException {
        while (true) {
            a aVarA = a.a(mVar, a0Var);
            if (aVarA.f14251a == i8) {
                return aVarA;
            }
            r.i("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f14251a);
            long j8 = aVarA.f14252b + 8;
            if (j8 > 2147483647L) {
                throw m2.d("Chunk is too large (~2GB+) to skip; id: " + aVarA.f14251a);
            }
            mVar.l((int) j8);
        }
    }

    public static Pair<Long, Long> e(m mVar) throws IOException {
        mVar.k();
        a aVarD = d(1684108385, mVar, new a0(8));
        mVar.l(8);
        return Pair.create(Long.valueOf(mVar.getPosition()), Long.valueOf(aVarD.f14252b));
    }
}
