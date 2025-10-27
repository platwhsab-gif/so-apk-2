package m2;

import android.text.TextUtils;
import java.util.ArrayList;
import p2.a0;
import v0.m2;

/* loaded from: classes.dex */
public final class h extends d2.g {

    /* renamed from: o, reason: collision with root package name */
    private final a0 f14669o;

    /* renamed from: p, reason: collision with root package name */
    private final c f14670p;

    public h() {
        super("WebvttDecoder");
        this.f14669o = new a0();
        this.f14670p = new c();
    }

    private static int C(a0 a0Var) {
        int i8 = -1;
        int iE = 0;
        while (i8 == -1) {
            iE = a0Var.e();
            String strO = a0Var.o();
            i8 = strO == null ? 0 : "STYLE".equals(strO) ? 2 : strO.startsWith("NOTE") ? 1 : 3;
        }
        a0Var.O(iE);
        return i8;
    }

    private static void D(a0 a0Var) {
        while (!TextUtils.isEmpty(a0Var.o())) {
        }
    }

    @Override // d2.g
    protected d2.h A(byte[] bArr, int i8, boolean z8) throws d2.j {
        e eVarN;
        this.f14669o.M(bArr, i8);
        ArrayList arrayList = new ArrayList();
        try {
            i.e(this.f14669o);
            while (!TextUtils.isEmpty(this.f14669o.o())) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int iC = C(this.f14669o);
                if (iC == 0) {
                    return new k(arrayList2);
                }
                if (iC == 1) {
                    D(this.f14669o);
                } else if (iC == 2) {
                    if (!arrayList2.isEmpty()) {
                        throw new d2.j("A style block was found after the first cue.");
                    }
                    this.f14669o.o();
                    arrayList.addAll(this.f14670p.d(this.f14669o));
                } else if (iC == 3 && (eVarN = f.n(this.f14669o, arrayList)) != null) {
                    arrayList2.add(eVarN);
                }
            }
        } catch (m2 e8) {
            throw new d2.j(e8);
        }
    }
}
