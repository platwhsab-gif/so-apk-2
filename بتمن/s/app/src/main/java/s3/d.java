package s3;

import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import u3.g;

/* loaded from: classes.dex */
public final class d extends s3.a {

    /* renamed from: b, reason: collision with root package name */
    public int f16451b;

    /* renamed from: c, reason: collision with root package name */
    String f16452c;

    /* renamed from: d, reason: collision with root package name */
    public g.a f16453d;

    public static class a {
        public static d a(j jVar) {
            d dVar = new d();
            dVar.f16446a = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
            String strH = jVar.h(Constants.a("\u0086\u0087t\u0087\u0088\u0086"), null);
            if (strH == null) {
                f.t(null, "Missing status in response", new com.pushpole.sdk.internal.log.c("Message ID", dVar.f16446a));
                strH = "-1";
            }
            try {
                dVar.f16451b = Integer.parseInt(strH);
            } catch (NumberFormatException unused) {
                f.t(null, "Invalid status in response", new com.pushpole.sdk.internal.log.c("Status", strH, "Message ID", dVar.f16446a));
                dVar.f16451b = -2;
            }
            dVar.f16452c = jVar.h(Constants.a("x\u0085\u0085\u0082\u0085"), null);
            try {
                g.a aVarA = g.a.a(Integer.parseInt(jVar.h(Constants.a("\u0087\u008c\u0083x"), null)));
                if (aVarA == null) {
                    f.q(null, "Response received for invalid message type", new com.pushpole.sdk.internal.log.c("Message Type", jVar.h(Constants.a("\u0087\u008c\u0083x"), null)));
                    return null;
                }
                dVar.f16453d = aVarA;
                return dVar;
            } catch (NumberFormatException unused2) {
                f.q(null, "Invalid Message Type for Response message: %s", jVar.h(Constants.a("\u0087\u008c\u0083x"), null));
                return null;
            }
        }
    }

    @Override // s3.a
    public final b a() {
        return b.DOWNSTREAM;
    }
}
