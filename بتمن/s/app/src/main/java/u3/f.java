package u3;

import com.pushpole.sdk.Constants;
import g4.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g;

/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: b, reason: collision with root package name */
    List<q3.a> f17062b;

    public static class a extends h {
        @Override // u3.h
        public final g a(j jVar) {
            f fVar = new f();
            h.b(fVar, jVar);
            g4.d dVarQ = jVar.q(Constants.a("\u0087DG"));
            if (dVarQ != null) {
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < dVarQ.size(); i8++) {
                    arrayList.add(q3.a.c(dVarQ.j(i8)));
                }
                fVar.f17062b = arrayList;
            }
            return fVar;
        }
    }

    @Override // u3.g, s3.a
    public final j b() {
        g4.d dVar = new g4.d();
        List<q3.a> list = this.f17062b;
        if (list != null) {
            Iterator<q3.a> it = list.iterator();
            while (it.hasNext()) {
                dVar.add(it.next().a());
            }
        }
        j jVarB = super.b();
        jVarB.put(Constants.a("\u0087DG"), dVar);
        return jVarB;
    }

    @Override // u3.g
    public final g.a c() {
        return g.a.SYNC_APPS;
    }
}
