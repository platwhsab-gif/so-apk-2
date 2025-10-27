package a1;

import a1.v;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.PictureFrame;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import v0.m2;

/* loaded from: classes.dex */
public final class t {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public v f186a;

        public a(v vVar) {
            this.f186a = vVar;
        }
    }

    public static boolean a(m mVar) throws IOException {
        p2.a0 a0Var = new p2.a0(4);
        mVar.n(a0Var.d(), 0, 4);
        return a0Var.E() == 1716281667;
    }

    public static int b(m mVar) throws IOException {
        mVar.k();
        p2.a0 a0Var = new p2.a0(2);
        mVar.n(a0Var.d(), 0, 2);
        int I = a0Var.I();
        int i8 = I >> 2;
        mVar.k();
        if (i8 == 16382) {
            return I;
        }
        throw m2.a("First frame does not start with sync code.", null);
    }

    public static Metadata c(m mVar, boolean z8) throws IOException {
        Metadata metadataA = new y().a(mVar, z8 ? null : r1.b.f16324b);
        if (metadataA == null || metadataA.d() == 0) {
            return null;
        }
        return metadataA;
    }

    public static Metadata d(m mVar, boolean z8) throws IOException {
        mVar.k();
        long jE = mVar.e();
        Metadata metadataC = c(mVar, z8);
        mVar.l((int) (mVar.e() - jE));
        return metadataC;
    }

    public static boolean e(m mVar, a aVar) throws IOException {
        v vVarA;
        mVar.k();
        p2.z zVar = new p2.z(new byte[4]);
        mVar.n(zVar.f15940a, 0, 4);
        boolean zG = zVar.g();
        int iH = zVar.h(7);
        int iH2 = zVar.h(24) + 4;
        if (iH == 0) {
            vVarA = h(mVar);
        } else {
            v vVar = aVar.f186a;
            if (vVar == null) {
                throw new IllegalArgumentException();
            }
            if (iH == 3) {
                vVarA = vVar.b(f(mVar, iH2));
            } else if (iH == 4) {
                vVarA = vVar.c(j(mVar, iH2));
            } else {
                if (iH != 6) {
                    mVar.l(iH2);
                    return zG;
                }
                p2.a0 a0Var = new p2.a0(iH2);
                mVar.readFully(a0Var.d(), 0, iH2);
                a0Var.P(4);
                vVarA = vVar.a(com.google.common.collect.q.s(PictureFrame.a(a0Var)));
            }
        }
        aVar.f186a = vVarA;
        return zG;
    }

    private static v.a f(m mVar, int i8) throws IOException {
        p2.a0 a0Var = new p2.a0(i8);
        mVar.readFully(a0Var.d(), 0, i8);
        return g(a0Var);
    }

    public static v.a g(p2.a0 a0Var) {
        a0Var.P(1);
        int iF = a0Var.F();
        long jE = a0Var.e() + iF;
        int i8 = iF / 18;
        long[] jArrCopyOf = new long[i8];
        long[] jArrCopyOf2 = new long[i8];
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                break;
            }
            long jV = a0Var.v();
            if (jV == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i9);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i9);
                break;
            }
            jArrCopyOf[i9] = jV;
            jArrCopyOf2[i9] = a0Var.v();
            a0Var.P(2);
            i9++;
        }
        a0Var.P((int) (jE - a0Var.e()));
        return new v.a(jArrCopyOf, jArrCopyOf2);
    }

    private static v h(m mVar) throws IOException {
        byte[] bArr = new byte[38];
        mVar.readFully(bArr, 0, 38);
        return new v(bArr, 4);
    }

    public static void i(m mVar) throws IOException {
        p2.a0 a0Var = new p2.a0(4);
        mVar.readFully(a0Var.d(), 0, 4);
        if (a0Var.E() != 1716281667) {
            throw m2.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(m mVar, int i8) throws IOException {
        p2.a0 a0Var = new p2.a0(i8);
        mVar.readFully(a0Var.d(), 0, i8);
        a0Var.P(4);
        return Arrays.asList(h0.j(a0Var, false, false).f147b);
    }
}
