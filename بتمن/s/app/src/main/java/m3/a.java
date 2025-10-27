package m3;

import android.content.Context;
import com.pushpole.sdk.Constants;
import g4.j;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o3.q;
import o3.q.a;

@c4.c
@c4.a
/* loaded from: classes.dex */
public final class a extends c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        if (jVar == null || !jVar.k("force", false)) {
            long jB = y3.b.e(context).b("collection_period_t14", 1209600000L);
            Long lValueOf = Long.valueOf(y3.b.e(context).b("last_collection_t14", 0L));
            if (jB == -1) {
                com.pushpole.sdk.internal.log.f.q("Skipping app list collection, the collection has been cancelled and should not run", new Object[0]);
            } else {
                Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
                if (lValueOf.longValue() <= 0 || lValueOf2.longValue() <= lValueOf.longValue() || lValueOf2.longValue() - lValueOf.longValue() >= jB) {
                    y3.b.e(context).j("last_collection_t14", lValueOf2.longValue());
                } else {
                    com.pushpole.sdk.internal.log.f.p("Skipping app list collection since it has already been run in this interval", new com.pushpole.sdk.internal.log.c("Last Run", String.valueOf(lValueOf), "Now", String.valueOf(lValueOf2), "Period", String.valueOf(jB)));
                }
            }
            return b4.d.f2945g;
        }
        q qVar = new q(context);
        List<q3.a> listA = new q3.b(qVar.f15394a).a();
        Collections.sort(listA, qVar.new a());
        Collections.sort(listA);
        Iterator<q3.a> it = listA.iterator();
        while (it.hasNext()) {
            c.b(context, it.next().a(), Constants.a("\u0087DG"));
        }
        return b4.d.f2945g;
    }
}
