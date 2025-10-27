package w3;

import android.content.ContentValues;
import android.content.Context;
import com.pushpole.sdk.Constants;
import com.pushpole.sdk.internal.log.f;
import g4.j;
import java.util.Iterator;
import java.util.Map;
import u3.d;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    private static c f18317b;

    /* renamed from: a, reason: collision with root package name */
    private Context f18318a;

    private c(Context context) {
        this.f18318a = context;
    }

    public static c a(Context context) {
        if (f18317b == null) {
            synchronized (c.class) {
                if (f18317b == null) {
                    f18317b = new c(context);
                }
            }
        }
        c cVar = f18317b;
        cVar.f18318a = context;
        return cVar;
    }

    private synchronized void b() {
        if (y3.b.e(this.f18318a).a("_$_sch_total_size", 0) >= 3000) {
            g(false);
        }
    }

    private boolean h(String str) {
        y3.b bVarE;
        String strConcat;
        boolean z8 = true;
        if (str.equals(Constants.a("\u0087D")) || str.equals(Constants.a("\u0087GD")) || str.equals(Constants.a("\u0087DE"))) {
            bVarE = y3.b.e(this.f18318a);
            strConcat = "$send_immediate_".concat(str);
        } else {
            bVarE = y3.b.e(this.f18318a);
            strConcat = "$send_immediate_".concat(str);
            z8 = false;
        }
        return bVarE.g(strConcat, z8);
    }

    private void i(String str, g4.d dVar) {
        j jVar = new j();
        new d.a();
        j jVarC = d.a.c(jVar);
        jVarC.put(str, dVar);
        new d(this.f18318a).a(jVarC);
    }

    private void j(String str, j jVar) {
        g4.d dVar = new g4.d();
        dVar.add(jVar);
        i(str, dVar);
    }

    private void k(String str, String str2) {
        j jVar = new j();
        jVar.put(str, str2);
        j(str, jVar);
    }

    private synchronized void l(String str, g4.d dVar) {
        new y3.d(this.f18318a).a(dVar, str);
        f.l("SendManager saved ListPack to DB", new com.pushpole.sdk.internal.log.c("Type", str, "listPack", dVar.g(), "size", String.valueOf(dVar.g().getBytes().length)));
        b();
    }

    private synchronized void m(String str, j jVar) {
        long jInsert;
        y3.d dVar = new y3.d(this.f18318a);
        if (jVar == null) {
            jInsert = 0;
        } else {
            String string = jVar.i().toString();
            ContentValues contentValues = new ContentValues();
            contentValues.put("col_json", string);
            contentValues.put("col_type", str);
            jInsert = dVar.f19128a.insert("_collection_data", null, contentValues);
            if (jInsert == -1) {
                f.p("Inserting data to CollectionDB failed.", new com.pushpole.sdk.internal.log.c("collection-type", str, "Data", string));
            } else {
                dVar.c(string.getBytes().length);
            }
        }
        if (jInsert > 0) {
            f.l("SendManager saved pack to DB", new com.pushpole.sdk.internal.log.c("Type", str, "data", jVar.i().toString(), "size", String.valueOf(jVar.i().toString().getBytes().length)));
        }
        b();
    }

    private synchronized void n(String str, String str2) {
        long jInsert;
        y3.d dVar = new y3.d(this.f18318a);
        if (str2 == null || str2.isEmpty()) {
            jInsert = 0;
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("col_json", str2);
            contentValues.put("col_type", str);
            jInsert = dVar.f19128a.insert("_collection_data", null, contentValues);
            dVar.c(str2.getBytes().length);
        }
        if (jInsert > 0) {
            f.l("SendManager saved string to DB", new com.pushpole.sdk.internal.log.c("Type", str, "data", str2, "size", String.valueOf(str2.getBytes().length)));
        }
        b();
    }

    public final void c(String str, g4.d dVar) {
        if (h(str)) {
            i(str, dVar);
        } else {
            l(str, dVar);
        }
    }

    public final void d(String str, j jVar) {
        if (h(str)) {
            j(str, jVar);
        } else {
            m(str, jVar);
        }
    }

    public final void e(String str, String str2) {
        if (h(str)) {
            k(str, str2);
        } else {
            n(str, str2);
        }
    }

    public final void f(String str, boolean z8) {
        y3.b.e(this.f18318a).l("$send_immediate_".concat(String.valueOf(str)), z8);
    }

    public final synchronized void g(boolean z8) {
        int length;
        y3.d dVar = new y3.d(this.f18318a);
        Map<String, g4.d> mapB = dVar.b();
        d dVar2 = new d(this.f18318a);
        j jVar = new j();
        Iterator<String> it = mapB.keySet().iterator();
        long j8 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            for (int i8 = 0; i8 < mapB.get(next).size(); i8++) {
                if (!jVar.containsKey(next)) {
                    jVar.put(next, new g4.d());
                }
                try {
                    j jVarJ = mapB.get(next).j(i8);
                    jVar.q(next).add(jVarJ);
                    length = jVarJ.i().toString().getBytes().length;
                } catch (ClassCastException unused) {
                    String strI = mapB.get(next).i(i8);
                    jVar.q(next).add(strI);
                    length = strI.getBytes().length;
                }
                j8 += length;
                if (j8 >= 3000) {
                    new d.a();
                    dVar2.a(d.a.c(jVar));
                    jVar = new j();
                    j8 = 0;
                }
            }
        }
        dVar.f19128a.delete("_collection_data", null, null);
        dVar.f19128a.execSQL("VACUUM");
        y3.b.e(this.f18318a).i("_$_sch_total_size", 0);
        if (z8 && j8 > 0) {
            new d.a();
            dVar2.a(d.a.c(jVar));
        }
        if (!z8) {
            for (String str : jVar.keySet()) {
                dVar.a(jVar.q(str), str);
            }
        }
    }
}
