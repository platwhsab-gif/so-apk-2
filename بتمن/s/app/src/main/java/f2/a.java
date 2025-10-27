package f2;

import d2.g;
import d2.h;
import java.util.List;
import p2.a0;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: o, reason: collision with root package name */
    private final b f11495o;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        a0 a0Var = new a0(list.get(0));
        this.f11495o = new b(a0Var.I(), a0Var.I());
    }

    @Override // d2.g
    protected h A(byte[] bArr, int i8, boolean z8) {
        if (z8) {
            this.f11495o.r();
        }
        return new c(this.f11495o.b(bArr, i8));
    }
}
