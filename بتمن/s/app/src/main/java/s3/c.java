package s3;

import android.content.Context;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import t3.h;
import u3.g;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f16450a;

    public static class a extends Exception {
        public a(String str) {
            super("No message stored with message id ".concat(String.valueOf(str)));
        }
    }

    public static class b extends Exception {
        public b(String str) {
            super("No pack stored with message id ".concat(String.valueOf(str)));
        }
    }

    private c() {
    }

    public static String a(String str) {
        return "M##".concat(String.valueOf(str));
    }

    public static String b(s3.a aVar) {
        return a(aVar.f16446a);
    }

    public static s3.a c(Context context, String str) throws a {
        if (str == null) {
            throw new a(null);
        }
        j jVarC = y3.b.e(context).c(a(str));
        if (jVarC == null) {
            throw new a(str);
        }
        String strH = jVarC.h(Constants.a("\u0080x\u0086\u0086tzxrw|\u0085xv\u0087|\u0082\u0081"), null);
        if (strH == null) {
            f.q("Invalid message json when retrieving from message store: no message direction", new Object[0]);
            throw new a(str);
        }
        try {
            s3.b bVarValueOf = s3.b.valueOf(strH);
            String strH2 = jVarC.h(Constants.a("\u0087\u008c\u0083x"), null);
            if (bVarValueOf.equals(s3.b.DOWNSTREAM)) {
                try {
                    h.a aVarA = h.a.a(Integer.parseInt(strH2));
                    if (aVarA != null) {
                        return aVarA.f16548w.a(jVarC);
                    }
                    throw new IllegalArgumentException();
                } catch (IllegalArgumentException unused) {
                    f.p("Invalid message type when retrieving from message store", new com.pushpole.sdk.internal.log.c("Message Type", strH2, "Message Direction", strH));
                    throw new a(str);
                }
            }
            if (!bVarValueOf.equals(s3.b.UPSTREAM)) {
                throw new a(str);
            }
            try {
                g.a aVarA2 = g.a.a(Integer.parseInt(strH2));
                if (aVarA2 != null) {
                    return aVarA2.f17075l.a(jVarC);
                }
                throw new IllegalArgumentException();
            } catch (IllegalArgumentException unused2) {
                f.p("Invalid message type when retrieving from message store", new com.pushpole.sdk.internal.log.c("Message Type", strH2));
                throw new a(str);
            }
        } catch (IllegalArgumentException unused3) {
            f.p("Invalid message direction when retrieving from message store", new com.pushpole.sdk.internal.log.c("Message Direction", strH));
            throw new a(str);
        }
    }

    public static c d() {
        if (f16450a == null) {
            synchronized (c.class) {
                if (f16450a == null) {
                    f16450a = new c();
                }
            }
        }
        return f16450a;
    }

    public static void e(Context context, j jVar, String str) {
        if (str == null) {
            f.q("Storing message without id", new Object[0]);
        }
        jVar.put(Constants.a("\u0080x\u0086\u0086tzxrw|\u0085xv\u0087|\u0082\u0081"), s3.b.UPSTREAM.toString());
        jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), str);
        y3.b.e(context).f(a(str), jVar);
    }

    public static void f(Context context, s3.a aVar) {
        if (aVar.f16446a == null) {
            f.q("Storing message without id", new Object[0]);
        }
        j jVarB = aVar.b();
        jVarB.put(Constants.a("\u0080x\u0086\u0086tzxrw|\u0085xv\u0087|\u0082\u0081"), aVar.a().toString());
        jVarB.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), aVar.f16446a);
        y3.b.e(context).f(a(aVar.f16446a), jVarB);
    }
}
