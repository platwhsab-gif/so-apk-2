package u3;

import com.pushpole.sdk.Constants;
import g4.j;
import u3.g;

/* loaded from: classes.dex */
public final class c extends g {

    /* renamed from: b, reason: collision with root package name */
    public String f17047b;

    /* renamed from: c, reason: collision with root package name */
    public String f17048c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f17049d;

    public static class a extends h {
        @Override // u3.h
        public final g a(j jVar) {
            Integer numValueOf;
            c cVar = new c();
            h.b(cVar, jVar);
            cVar.f17047b = jVar.h(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), "");
            cVar.f17048c = jVar.h(Constants.a("\u0086\u0087t\u0087\u0088\u0086"), "");
            try {
                numValueOf = Integer.valueOf(Integer.parseInt(jVar.h(Constants.a("u\u0087\u0081r|w"), "")));
            } catch (NumberFormatException unused) {
                numValueOf = null;
            }
            cVar.f17049d = numValueOf;
            return cVar;
        }
    }

    @Override // u3.g, s3.a
    public final j b() {
        j jVar = new j();
        jVar.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), this.f17047b);
        jVar.put(Constants.a("\u0086\u0087t\u0087\u0088\u0086"), this.f17048c);
        if (this.f17049d != null) {
            jVar.put(Constants.a("u\u0087\u0081r|w"), String.valueOf(this.f17049d));
        }
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        return jVar;
    }

    @Override // u3.g
    public final g.a c() {
        return g.a.NOTIFICATION;
    }
}
