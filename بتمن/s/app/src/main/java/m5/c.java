package m5;

import i5.j;
import i5.k;

/* loaded from: classes.dex */
class c implements k.c {

    /* renamed from: g, reason: collision with root package name */
    private a f14690g;

    c(a aVar) {
        this.f14690g = aVar;
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        String str = jVar.f12313a;
        str.hashCode();
        if (str.equals("check")) {
            dVar.a(this.f14690g.b());
        } else {
            dVar.c();
        }
    }
}
