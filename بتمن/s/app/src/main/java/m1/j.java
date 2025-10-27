package m1;

import java.io.IOException;
import m1.b;
import m1.l;
import m1.x;
import p2.m0;

/* loaded from: classes.dex */
public final class j implements l.b {

    /* renamed from: a, reason: collision with root package name */
    private int f14535a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f14536b;

    @Override // m1.l.b
    public l a(l.a aVar) throws IOException {
        int i8;
        int i9 = m0.f15859a;
        if (i9 < 23 || ((i8 = this.f14535a) != 1 && (i8 != 0 || i9 < 31))) {
            return new x.b().a(aVar);
        }
        int iK = p2.v.k(aVar.f14544c.f17538r);
        p2.r.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + m0.k0(iK));
        return new b.C0175b(iK, this.f14536b).a(aVar);
    }
}
