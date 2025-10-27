package f4;

import android.content.Context;
import android.util.Log;
import com.pushpole.sdk.Constants;
import g4.j;
import g4.m;
import java.io.IOException;
import s3.c;

/* loaded from: classes.dex */
public class f implements b4.c {
    @Override // b4.c
    public final int a(Context context, j jVar) {
        if (jVar == null) {
            com.pushpole.sdk.internal.log.f.q("No data given to UpstreamSendTask, possibly because of a clean data", new Object[0]);
            return b4.d.f2946h;
        }
        String strH = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
        try {
            s3.c.d();
            if (strH == null) {
                throw new c.b(null);
            }
            j jVarC = y3.b.e(context).c(s3.c.a(strH));
            if (jVarC == null) {
                throw new c.b(strH);
            }
            if (!s3.b.UPSTREAM.name().equals(jVarC.h(Constants.a("\u0080x\u0086\u0086tzxrw|\u0085xv\u0087|\u0082\u0081"), null))) {
                com.pushpole.sdk.internal.log.f.h("Downstream message given for Upstream Send Task", new Object[0]);
                return b4.d.f2946h;
            }
            try {
                new w3.d(context).b(jVarC);
                s3.c.d();
                y3.b.e(context).h(s3.c.a(strH));
                return b4.d.f2945g;
            } catch (m | IOException | k3.e e8) {
                com.pushpole.sdk.internal.log.f.q("Sending Upstream Message failed in UpstreamSendTask class- " + e8.getLocalizedMessage(), new Object[0]);
                Log.e("PushPole", "Sending upstream message failed", e8);
                return b4.d.f2947i;
            }
        } catch (c.b unused) {
            com.pushpole.sdk.internal.log.f.s("Invalid message id given for Upstream Send Task", new com.pushpole.sdk.internal.log.c("Message ID", strH));
            return b4.d.f2946h;
        }
    }
}
