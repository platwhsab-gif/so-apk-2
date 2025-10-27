package u3;

import com.pushpole.sdk.Constants;
import g4.j;
import u3.g;

/* loaded from: classes.dex */
public final class b extends g {

    /* renamed from: b, reason: collision with root package name */
    boolean f17044b;

    /* renamed from: c, reason: collision with root package name */
    String f17045c;

    /* renamed from: d, reason: collision with root package name */
    String f17046d;

    public static class a extends h {
        @Override // u3.h
        public final /* synthetic */ g a(j jVar) {
            b bVar = new b();
            h.b(bVar, jVar);
            bVar.f17044b = "true".equals(jVar.h(Constants.a("\u0087DD"), "false"));
            bVar.f17045c = jVar.h(Constants.a("|\u0083"), null);
            bVar.f17046d = jVar.h(Constants.a("\u0081x\u0087\u008a\u0082\u0085~r\u0087\u008c\u0083x"), null);
            return bVar;
        }
    }

    @Override // u3.g, s3.a
    public final j b() {
        j jVarB = super.b();
        jVarB.put(Constants.a("\u0087DD"), String.valueOf(this.f17044b));
        if (this.f17045c != null) {
            jVarB.put(Constants.a("|\u0083"), this.f17045c);
        }
        if (this.f17046d != null) {
            jVarB.put(Constants.a("\u0081x\u0087\u008a\u0082\u0085~r\u0087\u008c\u0083x"), this.f17046d);
        }
        return jVarB;
    }

    @Override // u3.g
    public final g.a c() {
        return g.a.OPEN_APP;
    }
}
