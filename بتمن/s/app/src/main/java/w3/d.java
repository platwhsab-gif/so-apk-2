package w3;

import android.content.Context;
import android.database.SQLException;
import com.google.firebase.messaging.RemoteMessage;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.PushPole;
import com.pushpole.sdk.internal.log.f;
import com.pushpole.sdk.internal.log.h;
import g4.j;
import g4.k;
import g4.m;
import java.io.IOException;
import java.util.Map;
import k3.e;
import o3.i;
import o3.n;
import u3.g;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public Context f18319a;

    /* renamed from: b, reason: collision with root package name */
    private i f18320b;

    public d(Context context) {
        this.f18319a = context;
    }

    public final void a(j jVar) {
        String strH = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
        try {
            b(jVar);
        } catch (m | IOException | e e8) {
            f.s("Sending Upstream Message failed in UpstreamSender.sendMessage() - " + e8.getLocalizedMessage(), new com.pushpole.sdk.internal.log.c("Message ID", strH, "Message Type", "Refactored Upstream Message"));
            s3.c.d();
            s3.c.e(this.f18319a, jVar, strH);
            b4.e.e(this.f18319a).h(f4.f.class, jVar, null);
        }
    }

    public final void b(j jVar) throws m, IOException, SQLException, e {
        h.b(this.f18319a, "$stats_send_attempts");
        c(jVar);
        Map<String, String> mapD = k.d(jVar);
        String strH = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
        f.l("Sending Upstream Message", new com.pushpole.sdk.internal.log.c("Message ID", strH, "Message Type", g.a.REFACTORED_UPSTREAM.toString(), "Data", mapD.toString(), "Size", String.valueOf(jVar.i().toString().getBytes().length)));
        k3.f fVarB = k3.f.b(this.f18319a);
        PushPole.a(this.f18319a, fVarB).b(new RemoteMessage.a(fVarB.i() + "@gcm.googleapis.com").c(strH).b(mapD).a());
        y3.c cVarE = y3.c.e(this.f18319a);
        cVarE.f();
        if (cVarE.h(strH)) {
            return;
        }
        cVarE.a(jVar, strH);
        f.g("Sent Upstream Message stored in DB", new com.pushpole.sdk.internal.log.c("Message ID", strH, "Message Type ", "refactored upstream", "Size", String.valueOf(jVar.i().toString().getBytes().length)));
    }

    public final void c(j jVar) {
        if (k3.f.b(this.f18319a).l() == null) {
            f.t("InstanceId is null, resetting token state to 0.", new Object[0]);
            k3.f.b(this.f18319a);
            k3.f.d(this.f18319a, 0);
            new n(this.f18319a).a();
        }
        q3.c cVar = new q3.c(this.f18319a);
        jVar.put(Constants.a("|\u0081\u0086\u0087t\u0081vxr|w"), k3.f.b(this.f18319a).l());
        jVar.put(Constants.a("t\u0081w\u0085\u0082|wr|w"), cVar.e());
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        if (this.f18320b == null) {
            this.f18320b = new i(this.f18319a);
        }
        j jVarF = this.f18320b.f();
        if (jVarF.values().size() > 0) {
            jVar.put(Constants.a("vx\u007f\u007fr|\u0081y\u0082"), jVarF);
        }
        try {
            jVar.put(Constants.a("zt|w"), q3.c.f(this.f18319a));
        } catch (Exception unused) {
        }
        jVar.put(Constants.a("\u0083\u0089v"), "107029");
        jVar.put(Constants.a("t\u0083\u0083r|w"), k3.f.b(this.f18319a).f14017a.getPackageName());
    }
}
