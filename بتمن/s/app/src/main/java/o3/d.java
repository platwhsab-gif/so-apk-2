package o3;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import com.pushpole.sdk.Constants;

/* loaded from: classes.dex */
public final class d implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15366a;

    final class a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ g4.j f15367b;

        a(g4.j jVar) {
            this.f15367b = jVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            new w3.d(context).a(this.f15367b);
        }
    }

    public d(Context context) {
        this.f15366a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        com.pushpole.sdk.internal.log.f.m("Downstream message constant data", new Object[0]);
        g4.d dVar = new g4.d();
        dVar.add(b());
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("\u0087F"), dVar);
        jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), g4.b.b(15));
        b4.e.e(this.f15366a).g(new a(jVar));
    }

    public final g4.j b() {
        q3.d dVar = new q3.d(this.f15366a);
        g4.j jVar = new g4.j();
        jVar.put(Constants.a("u\u0085t\u0081w"), Build.MANUFACTURER);
        jVar.put(Constants.a("\u0080\u0082wx\u007f"), Build.MODEL);
        Point pointB = dVar.b();
        jVar.put(Constants.a("\u0086v\u0085xx\u0081"), String.format("%dx%d", Integer.valueOf(pointB.x), Integer.valueOf(pointB.y)));
        q3.c cVar = new q3.c(this.f15366a);
        jVar.put(Constants.a("wx\u0089|vxr|w"), cVar.a());
        String strC = cVar.c();
        if (strC != null && !strC.isEmpty()) {
            jVar.put(Constants.a("|\u0080x|"), strC);
        }
        String strG = cVar.g();
        if (strG != null && !strG.isEmpty() && !strG.equals(strC)) {
            jVar.put(Constants.a("|\u0080x|rE"), strG);
        }
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        return jVar;
    }
}
