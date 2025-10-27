package c1;

import com.google.common.collect.q;
import p2.a0;
import p2.m0;
import p2.r;
import v0.r1;

/* loaded from: classes.dex */
final class g implements a {

    /* renamed from: a, reason: collision with root package name */
    public final r1 f3109a;

    public g(r1 r1Var) {
        this.f3109a = r1Var;
    }

    private static String a(int i8) {
        switch (i8) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    private static String b(int i8) {
        if (i8 == 1) {
            return "audio/raw";
        }
        if (i8 == 85) {
            return "audio/mpeg";
        }
        if (i8 == 255) {
            return "audio/mp4a-latm";
        }
        if (i8 == 8192) {
            return "audio/ac3";
        }
        if (i8 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(a0 a0Var) {
        a0Var.P(4);
        int iP = a0Var.p();
        int iP2 = a0Var.p();
        a0Var.P(4);
        int iP3 = a0Var.p();
        String strA = a(iP3);
        if (strA != null) {
            r1.b bVar = new r1.b();
            bVar.j0(iP).Q(iP2).e0(strA);
            return new g(bVar.E());
        }
        r.i("StreamFormatChunk", "Ignoring track with unsupported compression " + iP3);
        return null;
    }

    public static a d(int i8, a0 a0Var) {
        if (i8 == 2) {
            return c(a0Var);
        }
        if (i8 == 1) {
            return e(a0Var);
        }
        r.i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + m0.k0(i8));
        return null;
    }

    private static a e(a0 a0Var) {
        int iU = a0Var.u();
        String strB = b(iU);
        if (strB == null) {
            r.i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iU);
            return null;
        }
        int iU2 = a0Var.u();
        int iP = a0Var.p();
        a0Var.P(6);
        int iB0 = m0.b0(a0Var.I());
        int iU3 = a0Var.u();
        byte[] bArr = new byte[iU3];
        a0Var.j(bArr, 0, iU3);
        r1.b bVar = new r1.b();
        bVar.e0(strB).H(iU2).f0(iP);
        if ("audio/raw".equals(strB) && iB0 != 0) {
            bVar.Y(iB0);
        }
        if ("audio/mp4a-latm".equals(strB) && iU3 > 0) {
            bVar.T(q.s(bArr));
        }
        return new g(bVar.E());
    }

    @Override // c1.a
    public int x() {
        return 1718776947;
    }
}
