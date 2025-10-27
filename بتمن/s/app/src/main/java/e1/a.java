package e1;

import a1.e0;
import e1.e;
import java.util.Collections;
import p2.a0;
import v0.m2;
import v0.r1;
import x0.a;

/* loaded from: classes.dex */
final class a extends e {

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f11233e = {5512, 11025, 22050, 44100};

    /* renamed from: b, reason: collision with root package name */
    private boolean f11234b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11235c;

    /* renamed from: d, reason: collision with root package name */
    private int f11236d;

    public a(e0 e0Var) {
        super(e0Var);
    }

    @Override // e1.e
    protected boolean b(a0 a0Var) throws e.a {
        r1.b bVarF0;
        if (this.f11234b) {
            a0Var.P(1);
        } else {
            int iC = a0Var.C();
            int i8 = (iC >> 4) & 15;
            this.f11236d = i8;
            if (i8 == 2) {
                bVarF0 = new r1.b().e0("audio/mpeg").H(1).f0(f11233e[(iC >> 2) & 3]);
            } else if (i8 == 7 || i8 == 8) {
                bVarF0 = new r1.b().e0(i8 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw").H(1).f0(8000);
            } else {
                if (i8 != 10) {
                    throw new e.a("Audio format not supported: " + this.f11236d);
                }
                this.f11234b = true;
            }
            this.f11258a.b(bVarF0.E());
            this.f11235c = true;
            this.f11234b = true;
        }
        return true;
    }

    @Override // e1.e
    protected boolean c(a0 a0Var, long j8) throws m2 {
        if (this.f11236d == 2) {
            int iA = a0Var.a();
            this.f11258a.d(a0Var, iA);
            this.f11258a.f(j8, 1, iA, 0, null);
            return true;
        }
        int iC = a0Var.C();
        if (iC != 0 || this.f11235c) {
            if (this.f11236d == 10 && iC != 1) {
                return false;
            }
            int iA2 = a0Var.a();
            this.f11258a.d(a0Var, iA2);
            this.f11258a.f(j8, 1, iA2, 0, null);
            return true;
        }
        int iA3 = a0Var.a();
        byte[] bArr = new byte[iA3];
        a0Var.j(bArr, 0, iA3);
        a.b bVarF = x0.a.f(bArr);
        this.f11258a.b(new r1.b().e0("audio/mp4a-latm").I(bVarF.f18405c).H(bVarF.f18404b).f0(bVarF.f18403a).T(Collections.singletonList(bArr)).E());
        this.f11235c = true;
        return false;
    }
}
