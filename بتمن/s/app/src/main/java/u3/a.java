package u3;

import com.pushpole.sdk.Constants;
import g4.j;
import u3.g;

/* loaded from: classes.dex */
public final class a extends g {

    /* renamed from: b, reason: collision with root package name */
    String f17043b;

    /* renamed from: u3.a$a, reason: collision with other inner class name */
    public static class C0207a extends h {
        public static a c(t3.h hVar) {
            String str = hVar.f16446a;
            a aVar = new a();
            aVar.f16446a = g4.b.b(15);
            aVar.f17043b = str;
            return aVar;
        }

        @Override // u3.h
        public final /* synthetic */ g a(j jVar) {
            a aVar = new a();
            h.b(aVar, jVar);
            aVar.f17043b = jVar.h(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), null);
            return aVar;
        }
    }

    @Override // u3.g, s3.a
    public final j b() {
        j jVarB = super.b();
        jVarB.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), this.f17043b);
        jVarB.put(Constants.a("\u0086\u0087t\u0087\u0088\u0086"), Constants.a("wx\u007f|\u0089x\u0085xw"));
        jVarB.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        return jVarB;
    }

    @Override // u3.g
    public final g.a c() {
        return g.a.DELIVERY;
    }
}
