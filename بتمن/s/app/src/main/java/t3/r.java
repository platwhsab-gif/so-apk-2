package t3;

import t3.h;

/* loaded from: classes.dex */
public final class r extends h {

    /* renamed from: c, reason: collision with root package name */
    g4.j f16586c;

    /* renamed from: d, reason: collision with root package name */
    g4.d f16587d;

    public static class a extends i {
        @Override // t3.i
        public final h a(g4.j jVar) {
            r rVar = new r();
            rVar.f16586c = jVar.f("update", null);
            rVar.f16587d = jVar.q("remove");
            return rVar;
        }
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.UPDATE_CONFIG;
    }

    public final g4.j d() {
        try {
            return this.f16586c;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String e() {
        try {
            return this.f16587d.toString();
        } catch (Exception unused) {
            return null;
        }
    }
}
