package t3;

import com.pushpole.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import t3.h;

/* loaded from: classes.dex */
public final class s extends h {

    /* renamed from: c, reason: collision with root package name */
    public List<x3.a> f16588c;

    /* renamed from: d, reason: collision with root package name */
    public List<x3.a> f16589d;

    public static class a extends i {
        @Override // t3.i
        public final h a(g4.j jVar) {
            s sVar = new s();
            i.b(sVar, jVar);
            g4.d dVarQ = jVar.q(Constants.a("\u0086\u0088u\u0086v\u0085|uxr\u0087\u0082"));
            g4.d dVarQ2 = jVar.q(Constants.a("\u0088\u0081\u0086\u0088u\u0086v\u0085|uxry\u0085\u0082\u0080"));
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (dVarQ != null) {
                for (int i8 = 0; i8 < dVarQ.size(); i8++) {
                    arrayList.add(new x3.a(dVarQ.i(i8)));
                }
            }
            if (dVarQ2 != null) {
                for (int i9 = 0; i9 < dVarQ2.size(); i9++) {
                    arrayList2.add(new x3.a(dVarQ2.i(i9)));
                }
            }
            sVar.f16588c = arrayList;
            sVar.f16589d = arrayList2;
            return sVar;
        }
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.UPDATE_SUBSCRIPTIONS;
    }
}
