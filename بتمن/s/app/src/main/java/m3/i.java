package m3;

import android.content.Context;
import com.pushpole.sdk.Constants;
import g4.f;
import g4.j;

@c4.c
@c4.a
/* loaded from: classes.dex */
public final class i extends c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        com.pushpole.sdk.internal.log.f.m("Running wifiList task", new Object[0]);
        if (jVar == null || !jVar.k("force", false)) {
            Long lValueOf = Long.valueOf(y3.b.e(context).b("collection_period_t16", 21600000L));
            Long lValueOf2 = Long.valueOf(y3.b.e(context).b("last_collection_t16", 0L));
            if (lValueOf.longValue() == -1) {
                com.pushpole.sdk.internal.log.f.q("Skipping wifi data collection, the collection has been cancelled and should not run", new Object[0]);
            } else {
                Long lValueOf3 = Long.valueOf(System.currentTimeMillis());
                if (lValueOf2.longValue() <= 0 || lValueOf3.longValue() <= lValueOf2.longValue() || lValueOf3.longValue() - lValueOf2.longValue() >= lValueOf.longValue()) {
                    y3.b.e(context).j("last_collection_t16", lValueOf3.longValue());
                    w3.c.a(context).c(Constants.a("\u0087DI"), new f.b().a(context));
                } else {
                    com.pushpole.sdk.internal.log.f.p("Skipping wifi data collection since it has already been run in this interval", new com.pushpole.sdk.internal.log.c("Last Run", String.valueOf(lValueOf2), "Now", String.valueOf(lValueOf3), "Period", String.valueOf(lValueOf)));
                }
            }
        } else {
            w3.c.a(context).c(Constants.a("\u0087DI"), new f.b().a(context));
        }
        return b4.d.f2945g;
    }
}
