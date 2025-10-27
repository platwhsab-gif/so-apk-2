package m3;

import android.content.Context;
import com.pushpole.sdk.Constants;
import g4.j;
import o3.u;

@c4.c
@c4.a
/* loaded from: classes.dex */
public final class h extends c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        com.pushpole.sdk.internal.log.f.m("Running var data task", new Object[0]);
        if (jVar == null || !jVar.k("force", false)) {
            Long lValueOf = Long.valueOf(y3.b.e(context).b("collection_period_t4", 172800000L));
            Long lValueOf2 = Long.valueOf(y3.b.e(context).b("last_collection_t4", 0L));
            if (lValueOf.longValue() == -1) {
                com.pushpole.sdk.internal.log.f.q("Skipping variable data collection, the collection has been cancelled and should not run", new Object[0]);
            } else {
                Long lValueOf3 = Long.valueOf(System.currentTimeMillis());
                if (lValueOf2.longValue() <= 0 || lValueOf3.longValue() <= lValueOf2.longValue() || lValueOf3.longValue() - lValueOf2.longValue() >= lValueOf.longValue()) {
                    y3.b.e(context).j("last_collection_t4", lValueOf3.longValue());
                    c.b(context, new u(context).b(), Constants.a("\u0087G"));
                } else {
                    com.pushpole.sdk.internal.log.f.p("Skipping variable data collection since it has already been run in this interval", new com.pushpole.sdk.internal.log.c("Last Run", String.valueOf(lValueOf2), "Now", String.valueOf(lValueOf3), "Period", String.valueOf(lValueOf)));
                }
            }
        } else {
            c.b(context, new u(context).b(), Constants.a("\u0087G"));
        }
        return b4.d.f2945g;
    }
}
