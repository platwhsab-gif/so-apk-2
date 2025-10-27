package e4;

import android.content.Context;
import com.evernote.android.job.c;
import com.evernote.android.job.d;
import com.evernote.android.job.e;
import com.evernote.android.job.h;
import com.evernote.android.job.i;
import com.evernote.android.job.l;
import com.pushpole.sdk.internal.log.f;

/* loaded from: classes.dex */
public class b implements e, d4.a {

    /* renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f11353a = true;

    public b(Context context) throws i {
        h.g(context);
        d.m(false);
        d.l(true);
        d.k(c.GCM, false);
        h.r().a(this);
    }

    private static void d(l.d dVar, c4.d dVar2) {
        dVar.y(dVar2.f3177h.booleanValue());
        dVar.x(dVar2.f3176g.booleanValue() ? l.f.CONNECTED : l.f.ANY);
    }

    @Override // d4.a
    public final void a(Context context, String str) {
        int iA;
        y3.b bVarE = y3.b.e(context);
        if (!bVarE.f19123a.contains(str) || (iA = bVarE.a(str, 0)) <= 0) {
            return;
        }
        h.g(context).b(iA);
        f.h("Cancel job :".concat(String.valueOf(iA)), new Object[0]);
    }

    @Override // com.evernote.android.job.e
    public com.evernote.android.job.b b(String str) {
        return new a(str);
    }

    @Override // d4.a
    public final void c(Context context, String str, c4.d dVar) {
        l lVarS;
        if (!f11353a && dVar.f3172c == null) {
            throw new AssertionError();
        }
        if (dVar.f3172c.longValue() <= 0) {
            l.d dVar2 = new l.d(str);
            d(dVar2, dVar);
            dVar2.u(dVar.f3171b.longValue() + 1, dVar.f3171b.longValue() + 1 + dVar.f3170a.longValue());
            lVarS = dVar2.s();
        } else {
            long jLongValue = dVar.f3172c.longValue();
            double dRandom = Math.random();
            Double.isNaN(jLongValue / 4);
            Long lValueOf = Long.valueOf((int) (dRandom * r2));
            l.d dVar3 = new l.d(str);
            d(dVar3, dVar);
            dVar3.v(jLongValue + lValueOf.longValue());
            lVarS = dVar3.s();
        }
        y3.b.e(context).i(str, lVarS.H());
    }
}
