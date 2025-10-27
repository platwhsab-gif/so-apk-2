package m2;

import d2.b;
import java.util.ArrayList;
import java.util.Collections;
import p2.a0;
import p2.m0;

/* loaded from: classes.dex */
public final class a extends d2.g {

    /* renamed from: o, reason: collision with root package name */
    private final a0 f14618o;

    public a() {
        super("Mp4WebvttDecoder");
        this.f14618o = new a0();
    }

    private static d2.b C(a0 a0Var, int i8) throws d2.j {
        CharSequence charSequenceQ = null;
        b.C0099b c0099bO = null;
        while (i8 > 0) {
            if (i8 < 8) {
                throw new d2.j("Incomplete vtt cue box header found.");
            }
            int iM = a0Var.m();
            int iM2 = a0Var.m();
            int i9 = iM - 8;
            String strE = m0.E(a0Var.d(), a0Var.e(), i9);
            a0Var.P(i9);
            i8 = (i8 - 8) - i9;
            if (iM2 == 1937011815) {
                c0099bO = f.o(strE);
            } else if (iM2 == 1885436268) {
                charSequenceQ = f.q(null, strE.trim(), Collections.emptyList());
            }
        }
        if (charSequenceQ == null) {
            charSequenceQ = "";
        }
        return c0099bO != null ? c0099bO.o(charSequenceQ).a() : f.l(charSequenceQ);
    }

    @Override // d2.g
    protected d2.h A(byte[] bArr, int i8, boolean z8) throws d2.j {
        this.f14618o.M(bArr, i8);
        ArrayList arrayList = new ArrayList();
        while (this.f14618o.a() > 0) {
            if (this.f14618o.a() < 8) {
                throw new d2.j("Incomplete Mp4Webvtt Top Level box header found.");
            }
            int iM = this.f14618o.m();
            if (this.f14618o.m() == 1987343459) {
                arrayList.add(C(this.f14618o, iM - 8));
            } else {
                this.f14618o.P(iM - 8);
            }
        }
        return new b(arrayList);
    }
}
