package b4;

import android.content.Context;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import o3.l;
import s3.c;
import t3.n;

@c4.a
/* loaded from: classes.dex */
public class a implements c {
    /* JADX WARN: Can't wrap try/catch for region: R(13:33|3|4|(2:6|(2:8|(10:10|(1:13)|18|35|19|20|21|(1:23)(3:24|(1:26)(1:28)|27)|29|30)(1:15))(1:16))(1:17)|14|18|35|19|20|21|(0)(0)|29|30) */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[Catch: Exception -> 0x00a6, TRY_ENTER, TryCatch #0 {Exception -> 0x00a6, blocks: (B:3:0x0002, B:13:0x001f, B:14:0x0025, B:19:0x0044, B:20:0x0048, B:23:0x0054, B:29:0x0088, B:24:0x0060, B:26:0x006c, B:27:0x007f, B:28:0x0083, B:15:0x002d, B:16:0x0034, B:17:0x003b), top: B:33:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: Exception -> 0x00a6, TryCatch #0 {Exception -> 0x00a6, blocks: (B:3:0x0002, B:13:0x001f, B:14:0x0025, B:19:0x0044, B:20:0x0048, B:23:0x0054, B:29:0x0088, B:24:0x0060, B:26:0x006c, B:27:0x007f, B:28:0x0083, B:15:0x002d, B:16:0x0034, B:17:0x003b), top: B:33:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r4, java.lang.String r5, int r6) {
        /*
            java.lang.String r0 = "\u008a|y|"
            g4.j r1 = new g4.j     // Catch: java.lang.Exception -> La6
            r1.<init>()     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = "\u0082\u0085|zr\u0080\u0086zr|w"
            java.lang.String r2 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            r1.put(r2, r5)     // Catch: java.lang.Exception -> La6
            r5 = 1
            java.lang.String r2 = "\u0086\u0087t\u0087\u0088\u0086"
            if (r6 == r5) goto L3b
            r5 = 2
            if (r6 == r5) goto L34
            r5 = 3
            if (r6 == r5) goto L2d
            r5 = 4
            if (r6 == r5) goto L1f
            goto L42
        L1f:
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = "w|\u0086tu\u007fxw"
        L25:
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> La6
            r1.put(r5, r6)     // Catch: java.lang.Exception -> La6
            goto L42
        L2d:
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = "|\u0086r\u0082yy"
            goto L25
        L34:
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = "yt|\u007fxw"
            goto L25
        L3b:
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = "\u0083\u0088u\u007f|\u0086{xw"
            goto L25
        L42:
            java.lang.String r5 = "none"
            java.lang.String r5 = g4.f.c(r4)     // Catch: g4.c -> L48 java.lang.Exception -> La6
        L48:
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r0)     // Catch: java.lang.Exception -> La6
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = "|\u0081\u0087x\u0085\u0081x\u0087"
            if (r6 == 0) goto L60
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r0)     // Catch: java.lang.Exception -> La6
            r1.put(r5, r6)     // Catch: java.lang.Exception -> La6
            goto L88
        L60:
            java.lang.String r6 = "\u0081\u0082\u0081x"
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> La6
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Exception -> La6
            if (r6 != 0) goto L83
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = "\u0080\u0082u|\u007fx"
            java.lang.String r0 = com.pushpole.sdk.Constants.a(r0)     // Catch: java.lang.Exception -> La6
            r1.put(r6, r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = "\u0081x\u0087\u008a\u0082\u0085~"
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r6)     // Catch: java.lang.Exception -> La6
        L7f:
            r1.put(r6, r5)     // Catch: java.lang.Exception -> La6
            goto L88
        L83:
            java.lang.String r6 = com.pushpole.sdk.Constants.a(r2)     // Catch: java.lang.Exception -> La6
            goto L7f
        L88:
            java.lang.String r5 = "\u0087|\u0080x"
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r5)     // Catch: java.lang.Exception -> La6
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> La6
            java.lang.String r6 = java.lang.String.valueOf(r2)     // Catch: java.lang.Exception -> La6
            r1.put(r5, r6)     // Catch: java.lang.Exception -> La6
            w3.c r4 = w3.c.a(r4)     // Catch: java.lang.Exception -> La6
            java.lang.String r5 = "\u0087K"
            java.lang.String r5 = com.pushpole.sdk.Constants.a(r5)     // Catch: java.lang.Exception -> La6
            r4.d(r5, r1)     // Catch: java.lang.Exception -> La6
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.a.b(android.content.Context, java.lang.String, int):void");
    }

    @Override // b4.c
    public final int a(Context context, j jVar) {
        if (jVar == null) {
            f.q("No data given to Notification Build Task", new Object[0]);
            return d.f2946h;
        }
        String strH = jVar.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), null);
        if (strH == null) {
            f.t("No message id given in Notification Build Task", new Object[0]);
            return d.f2946h;
        }
        try {
            s3.c.d();
            n nVar = (n) s3.c.c(context, strH);
            if (jVar.h(Constants.a("|\u0080tzxr\u0085x\u0087\u0085\u008c"), null) != null) {
                nVar.C = true;
            }
            try {
                new l(context).b(nVar);
                s3.c.d();
                if (nVar.f16446a == null) {
                    f.q("Deleting message without id", new Object[0]);
                }
                y3.b.e(context).h(s3.c.b(nVar));
                return d.f2945g;
            } catch (z3.a unused) {
                return d.f2947i;
            }
        } catch (ClassCastException unused2) {
            f.s("Invalid message given to Notification Build Task", new com.pushpole.sdk.internal.log.c("Message ID", strH));
            b(context, strH, 2);
            return d.f2946h;
        } catch (c.a unused3) {
            f.s("Message not found in Notification Build Task", new com.pushpole.sdk.internal.log.c("Message ID", strH));
            b(context, strH, 2);
            return d.f2946h;
        }
    }
}
