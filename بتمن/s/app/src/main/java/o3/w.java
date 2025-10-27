package o3;

import android.content.Context;
import com.google.firebase.messaging.RemoteMessage;
import com.pushpole.sdk.Constants;
import g4.f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import u3.i;

/* loaded from: classes.dex */
public final class w implements n3.a {

    /* renamed from: a, reason: collision with root package name */
    private Context f15403a;

    public w(Context context) {
        this.f15403a = context;
    }

    @Override // n3.a
    public final void a(t3.h hVar) {
        f.b bVar = new f.b();
        new i.a();
        g4.d dVarA = bVar.a(this.f15403a);
        u3.i iVar = new u3.i();
        iVar.f16446a = g4.b.b(15);
        if (iVar.f17077b == null) {
            iVar.f17077b = new ArrayList();
        }
        for (int i8 = 0; i8 < dVarA.size(); i8++) {
            iVar.f17077b.add(dVarA.j(i8));
        }
        w3.d dVar = new w3.d(this.f15403a);
        try {
            com.pushpole.sdk.internal.log.h.b(dVar.f18319a, "$stats_send_attempts");
            g4.j jVarB = iVar.b();
            dVar.c(jVarB);
            Map<String, String> mapD = g4.k.d(jVarB);
            com.pushpole.sdk.internal.log.f.l("Sending Upstream Message", new com.pushpole.sdk.internal.log.c("Message ID", iVar.f16446a, "Data", mapD.toString(), "Size", String.valueOf(jVarB.i().toString().length())));
            com.google.firebase.messaging.a.a().b(new RemoteMessage.a(k3.f.b(dVar.f18319a).i() + "@gcm.googleapis.com").c(iVar.f16446a).b(mapD).a());
            y3.c cVarE = y3.c.e(dVar.f18319a);
            cVarE.f();
            if (!cVarE.h(iVar.f16446a)) {
                cVarE.d(iVar);
                com.pushpole.sdk.internal.log.f.g("Sent Upstream Message stored in DB", new com.pushpole.sdk.internal.log.c("Message ID", iVar.f16446a, "Size", String.valueOf(jVarB.i().toString().length())));
            }
            com.pushpole.sdk.internal.log.h.b(dVar.f18319a, "$stats_sent_messages");
        } catch (g4.m | IOException e8) {
            com.pushpole.sdk.internal.log.f.s("Sending Upstream Message failed in UpstreamSender.sendMessage() - " + e8.getLocalizedMessage(), new com.pushpole.sdk.internal.log.c("Message ID", iVar.f16446a, "Message", iVar.b().i().toString()));
            s3.c.d();
            s3.c.f(dVar.f18319a, iVar);
            g4.j jVar = new g4.j();
            jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), iVar.f16446a);
            b4.e.e(dVar.f18319a).h(f4.f.class, jVar, null);
        }
    }
}
