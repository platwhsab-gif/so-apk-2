package w3;

import android.content.Context;
import b4.e;
import c4.d;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.a;
import f4.f;
import g4.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import t3.h;
import t3.i;
import u3.a;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static String[] f18310b = {Constants.a("\u0087D"), Constants.a("\u0087F"), Constants.a("\u0087G"), Constants.a("\u0087H"), Constants.a("\u0087DC"), Constants.a("\u0087DG"), Constants.a("\u0087DE"), Constants.a("\u0087DI"), Constants.a("\u0087J"), Constants.a("\u0087DK"), Constants.a("\u0087EG"), Constants.a("\u0087ED"), Constants.a("\u0087EE"), Constants.a("\u0087FC"), Constants.a("\u0087FD"), Constants.a("\u0087FE"), Constants.a("\u0087EH"), Constants.a("\u0087EF"), Constants.a("\u0087EI"), Constants.a("\u0087I"), Constants.a("\u0087FF"), Constants.a("\u0087EJ"), Constants.a("\u0087EK"), Constants.a("\u0087EL"), Constants.a("\u0087K"), "t61"};

    /* renamed from: a, reason: collision with root package name */
    public Context f18311a;

    /* renamed from: w3.a$a, reason: collision with other inner class name */
    public class C0217a extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ s3.d f18312b;

        public C0217a(s3.d dVar) {
            this.f18312b = dVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            n3.d dVar = this.f18312b.f16453d.f17076m;
            if (dVar != null) {
                dVar.b(a.this.f18311a).b(this.f18312b);
            }
        }
    }

    final class b extends b4.b {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ n3.a f18314b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ h f18315c;

        b(n3.a aVar, h hVar) {
            this.f18314b = aVar;
            this.f18315c = hVar;
        }

        @Override // b4.b
        public final void b(Context context) {
            this.f18314b.a(this.f18315c);
        }
    }

    public a(Context context) {
        this.f18311a = context;
    }

    public static String b(j jVar, Context context) {
        String strB = g4.b.b(15);
        jVar.put(Constants.a("\u0080x\u0086\u0086tzxr|w"), strB);
        s3.c.d();
        s3.c.e(context, jVar, strB);
        e.e(context).h(f.class, jVar, new d.a().g(960000L).c(60000L).f3178a);
        return strB;
    }

    private void d(j jVar) {
        Object[] array = jVar.keySet().toArray();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(Arrays.asList(f18310b));
        int i8 = 0;
        for (Object obj : array) {
            String str = (String) obj;
            if (arrayList2.contains(str)) {
                arrayList.add(str);
            }
        }
        if (arrayList.size() < 2) {
            String[] strArr = new String[2];
            strArr[0] = "type";
            strArr[1] = arrayList.size() > 0 ? (String) arrayList.get(0) : "is empty";
            com.pushpole.sdk.internal.log.f.s("MessageTooBig contains only one key and can not split it.", new com.pushpole.sdk.internal.log.c(strArr));
            return;
        }
        Iterator it = arrayList.iterator();
        String str2 = "";
        while (it.hasNext()) {
            String str3 = (String) it.next();
            int length = jVar.q(str3).g().length();
            if (length > i8) {
                str2 = str3;
                i8 = length;
            }
        }
        j jVar2 = new j();
        jVar2.put(str2, jVar.q(str2));
        b(jVar2, this.f18311a);
        j jVar3 = new j();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str4 = (String) it2.next();
            if (!str4.equals(str2) && arrayList2.contains(str4)) {
                jVar3.put(str4, jVar.q(str4));
            }
        }
        b(jVar3, this.f18311a);
    }

    private boolean h(j jVar, String str) {
        if (!j(str)) {
            return false;
        }
        String strH = jVar.h(Constants.a("wx\u007ft\u008cr\u0088\u0081\u0087|\u007f\u007f"), "");
        if (strH.isEmpty() || !strH.equals(Constants.a("\u0082\u0083x\u0081rt\u0083\u0083"))) {
            return false;
        }
        jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
        jVar.put(Constants.a("\u0087\u008c\u0083x"), str.replace("t", ""));
        y3.b.e(this.f18311a).f(Constants.a("wx\u007ft\u008cxwr\u0081\u0082\u0087|y|vt\u0087|\u0082\u0081"), jVar);
        return true;
    }

    private void i(j jVar, String str) {
        if (j(str)) {
            if (!jVar.h(Constants.a("vt\u0081vx\u007fr\u0088\u0083wt\u0087x"), "").isEmpty()) {
                y3.b.e(this.f18311a).h(Constants.a("\u0088\u0083wt\u0087xrt\u0083\u0083r\u0081\u0082\u0087|y"));
            } else if (jVar.c(Constants.a("t\u0089rv\u0082wx"), -1) > 0) {
                jVar.put(Constants.a("\u0087|\u0080x"), String.valueOf(System.currentTimeMillis()));
                jVar.put(Constants.a("\u0087\u008c\u0083x"), str.replace("t", ""));
                y3.b.e(this.f18311a).f(Constants.a("\u0088\u0083wt\u0087xrt\u0083\u0083r\u0081\u0082\u0087|y"), jVar);
            }
        }
    }

    private static boolean j(String str) {
        if (str == null) {
            return false;
        }
        int i8 = -1;
        try {
            i8 = Integer.parseInt(str.replace("t", ""));
        } catch (Exception unused) {
        }
        return Constants.a("\u0087FD").equals(str) || Constants.a("\u0087FE").equals(str) || Constants.a("\u0087FC").equals(str) || i8 == h.a.NOTIFICATION.f16547v;
    }

    public final void c() {
        com.pushpole.sdk.internal.log.f.t("message deleted from gcm.send", new Object[0]);
        com.pushpole.sdk.internal.log.h.b(this.f18311a, "$stats_deleted_messages");
    }

    public final void e(String str) {
        com.pushpole.sdk.internal.log.f.l("Upstream Message Sent", new com.pushpole.sdk.internal.log.c("Message ID", str));
        int iK = y3.c.e(this.f18311a).k(str);
        if (iK != 1) {
            com.pushpole.sdk.internal.log.f.q("Removing sent upstream message with msgId=" + str + " from DB affected " + iK + " row instead of expected 1 row.", new Object[0]);
        }
        com.pushpole.sdk.internal.log.h.b(this.f18311a, "$stats_acked_messages");
    }

    public final void f(String str, j jVar, String str2) {
        h.a aVarA;
        long jC;
        boolean zJ = j(str2);
        try {
            aVarA = h.a.a(Integer.parseInt(str2.replace("t", "")));
        } catch (Exception unused) {
            aVarA = null;
        }
        if (aVarA == null) {
            com.pushpole.sdk.internal.log.f.p("Unsupported Message Received from GCM.", new com.pushpole.sdk.internal.log.c("msg", jVar.toString(), "Message Type", str2));
            com.pushpole.sdk.internal.log.h.b(this.f18311a, "$stats_bad_recv_messages");
            return;
        }
        i iVar = aVarA.f16548w;
        boolean zH = h(jVar, str2);
        i(jVar, str2);
        h hVarA = iVar.a(jVar);
        hVarA.f16446a = str;
        String strA = Constants.a("\u0086x\u0081wr|\u0080\u0080xw|t\u0087x");
        boolean zK = zJ ? jVar.k(strA, true) : jVar.k(strA, false);
        String strH = jVar.h(Constants.a("v\u0082\u007f\u007fxv\u0087|\u0082\u0081"), "");
        if (zJ) {
            c.a(this.f18311a).f(Constants.a("\u0087D"), zK);
        } else {
            c.a(this.f18311a).f(str2, zK);
        }
        if (hVarA.f16524b) {
            new a.C0207a();
            c.a(this.f18311a).d(Constants.a("\u0087D"), a.C0207a.c(hVarA).b());
        }
        String strA2 = Constants.a("\u0086v{xw\u0088\u007fx");
        a.d dVarA = a.d.a(str2);
        if (dVarA != null && strA2.equals(strH)) {
            try {
                jC = jVar.m(strA2);
            } catch (Exception unused2) {
                jC = jVar.c(strA2, 0);
            }
            y3.b.e(this.f18311a).j("collection_period_".concat(String.valueOf(dVarA)), jC);
            if (jC >= 60000) {
                a.c.a();
                a.c.c(this.f18311a, dVarA, jC);
            } else if (jC == -1) {
                a.c.a();
                a.c.b(this.f18311a, dVarA);
            }
        }
        if (dVarA == null || Constants.a("|\u0080\u0080xw|t\u0087x").equals(strH)) {
            com.pushpole.sdk.internal.log.h.b(this.f18311a, "$stats_recv_messages");
            long jB = y3.b.e(this.f18311a).b(Constants.a("7\u0082\u0083x\u0081rt\u0083\u0083r\u0087|\u0080x"), -1L);
            if ((jB == -1 || new Date().getTime() - jB > 60000) ? zH : false) {
                return;
            }
            e.e(this.f18311a).g(new b(aVarA.f16549x.a(this.f18311a), hVarA));
        }
    }

    public final void g(String str, String str2) {
        com.pushpole.sdk.internal.log.h.b(this.f18311a, "$stats_sent_errors");
        if (str2.contains("SERVICE_NOT_AVAILABLE") || str2.contains("TooManyMessages")) {
            j jVarI = y3.c.e(this.f18311a).i(str);
            if (jVarI == null) {
                return;
            }
            String strB = b(jVarI, this.f18311a);
            y3.c.e(this.f18311a).k(str);
            com.pushpole.sdk.internal.log.f.g("Failed upstream message dropped from DB and message rescheduled to be sent in 15 mins", new com.pushpole.sdk.internal.log.c("Failed Message ID= ", str, "New Message ID= ", strB, "Message Data=", jVarI.i().toString()));
        }
        if (!str2.contains("MessageTooBig")) {
            com.pushpole.sdk.internal.log.f.s("Upstream Message Failed with unexpected error- ".concat(str2), new com.pushpole.sdk.internal.log.c("Message ID", str, "Error", str2));
            return;
        }
        j jVarI2 = y3.c.e(this.f18311a).i(str);
        if (jVarI2 == null) {
            return;
        }
        y3.c.e(this.f18311a).k(str);
        d(jVarI2);
    }
}
