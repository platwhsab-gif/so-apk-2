package u3;

import com.pushpole.sdk.Constants;
import g4.j;
import java.util.ArrayList;
import java.util.List;
import u3.g;

/* loaded from: classes.dex */
public final class i extends g {

    /* renamed from: b, reason: collision with root package name */
    public List<j> f17077b;

    public static class a extends h {
        @Override // u3.h
        public final g a(j jVar) {
            i iVar = new i();
            h.b(iVar, jVar);
            g4.d dVarQ = jVar.q(Constants.a("\u0087DI"));
            if (dVarQ != null) {
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < dVarQ.size(); i8++) {
                    arrayList.add(dVarQ.j(i8));
                }
                iVar.f17077b = arrayList;
            }
            return iVar;
        }
    }

    @Override // u3.g, s3.a
    public final j b() {
        g4.d dVar = new g4.d();
        if (this.f17077b != null) {
            for (int i8 = 0; i8 < this.f17077b.size(); i8++) {
                dVar.add(i8, this.f17077b.get(i8));
            }
        }
        j jVarB = super.b();
        jVarB.put(Constants.a("\u0087DI"), dVar);
        return jVarB;
    }

    @Override // u3.g
    public final g.a c() {
        return g.a.WIFI_LIST;
    }
}
