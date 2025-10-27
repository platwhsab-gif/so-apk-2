package l4;

import a5.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import i5.j;
import i5.k;
import i5.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class c implements a5.a, k.c {

    /* renamed from: o, reason: collision with root package name */
    static String f14295o;

    /* renamed from: q, reason: collision with root package name */
    private static HandlerThread f14297q;

    /* renamed from: r, reason: collision with root package name */
    private static Handler f14298r;

    /* renamed from: g, reason: collision with root package name */
    private Context f14300g;

    /* renamed from: h, reason: collision with root package name */
    private k f14301h;

    /* renamed from: i, reason: collision with root package name */
    static final Map<String, Integer> f14289i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private static boolean f14290j = false;

    /* renamed from: k, reason: collision with root package name */
    private static int f14291k = 0;

    /* renamed from: l, reason: collision with root package name */
    static int f14292l = 0;

    /* renamed from: m, reason: collision with root package name */
    private static final Object f14293m = new Object();

    /* renamed from: n, reason: collision with root package name */
    private static final Object f14294n = new Object();

    /* renamed from: p, reason: collision with root package name */
    private static int f14296p = 0;

    /* renamed from: s, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    static final Map<Integer, l4.a> f14299s = new HashMap();

    class a implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f14302g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k.d f14303h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ l4.a f14304i;

        a(j jVar, k.d dVar, l4.a aVar) {
            this.f14302g = jVar;
            this.f14303h = dVar;
            this.f14304i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            c.this.P(this.f14304i, new n4.e(this.f14302g, this.f14303h));
        }
    }

    class b implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f14306g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k.d f14307h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ l4.a f14308i;

        b(j jVar, k.d dVar, l4.a aVar) {
            this.f14306g = jVar;
            this.f14307h = dVar;
            this.f14308i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            n4.c cVar;
            String strL;
            n4.e eVar = new n4.e(this.f14306g, this.f14307h);
            boolean zE = eVar.e();
            boolean zH = eVar.h();
            List list = (List) this.f14306g.a("operations");
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cVar = new n4.c((Map) it.next(), zE);
                strL = cVar.l();
                strL.hashCode();
                switch (strL) {
                    case "execute":
                        if (c.this.q(this.f14308i, cVar)) {
                            cVar.q(arrayList);
                        } else {
                            if (!zH) {
                                cVar.o(this.f14307h);
                                break;
                            }
                            cVar.p(arrayList);
                        }
                    case "insert":
                        if (c.this.y(this.f14308i, cVar)) {
                            cVar.q(arrayList);
                        } else {
                            if (!zH) {
                                cVar.o(this.f14307h);
                                break;
                            }
                            cVar.p(arrayList);
                        }
                    case "update":
                        if (c.this.R(this.f14308i, cVar)) {
                            cVar.q(arrayList);
                        } else {
                            if (!zH) {
                                cVar.o(this.f14307h);
                                break;
                            }
                            cVar.p(arrayList);
                        }
                    case "query":
                        if (c.this.P(this.f14308i, cVar)) {
                            cVar.q(arrayList);
                        } else {
                            if (!zH) {
                                cVar.o(this.f14307h);
                                break;
                            }
                            cVar.p(arrayList);
                        }
                    default:
                        this.f14307h.b("bad_param", "Batch method '" + strL + "' not supported", null);
                        break;
                }
                return;
            }
            k.d dVar = this.f14307h;
            if (zE) {
                dVar.a(null);
            } else {
                dVar.a(arrayList);
            }
        }
    }

    /* renamed from: l4.c$c, reason: collision with other inner class name */
    class RunnableC0171c implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f14310g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k.d f14311h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ l4.a f14312i;

        RunnableC0171c(j jVar, k.d dVar, l4.a aVar) {
            this.f14310g = jVar;
            this.f14311h = dVar;
            this.f14312i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            c.this.y(this.f14312i, new n4.e(this.f14310g, this.f14311h));
        }
    }

    class d implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ l4.a f14314g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ j f14315h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ k.d f14316i;

        d(l4.a aVar, j jVar, k.d dVar) {
            this.f14314g = aVar;
            this.f14315h = jVar;
            this.f14316i = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.r(this.f14314g, this.f14315h, this.f14316i) == null) {
                return;
            }
            this.f14316i.a(null);
        }
    }

    class e implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ j f14318g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k.d f14319h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ l4.a f14320i;

        e(j jVar, k.d dVar, l4.a aVar) {
            this.f14318g = jVar;
            this.f14319h = dVar;
            this.f14320i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            c.this.R(this.f14320i, new n4.e(this.f14318g, this.f14319h));
        }
    }

    class f implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f14322g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f14323h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ k.d f14324i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ Boolean f14325j;

        /* renamed from: k, reason: collision with root package name */
        final /* synthetic */ l4.a f14326k;

        /* renamed from: l, reason: collision with root package name */
        final /* synthetic */ j f14327l;

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f14328m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f14329n;

        f(boolean z8, String str, k.d dVar, Boolean bool, l4.a aVar, j jVar, boolean z9, int i8) {
            this.f14322g = z8;
            this.f14323h = str;
            this.f14324i = dVar;
            this.f14325j = bool;
            this.f14326k = aVar;
            this.f14327l = jVar;
            this.f14328m = z9;
            this.f14329n = i8;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.f14294n) {
                if (!this.f14322g) {
                    File file = new File(new File(this.f14323h).getParent());
                    if (!file.exists() && !file.mkdirs() && !file.exists()) {
                        this.f14324i.b("sqlite_error", "open_failed " + this.f14323h, null);
                        return;
                    }
                }
                try {
                    if (Boolean.TRUE.equals(this.f14325j)) {
                        this.f14326k.h();
                    } else {
                        this.f14326k.g();
                    }
                    synchronized (c.f14293m) {
                        if (this.f14328m) {
                            c.f14289i.put(this.f14323h, Integer.valueOf(this.f14329n));
                        }
                        c.f14299s.put(Integer.valueOf(this.f14329n), this.f14326k);
                    }
                    if (l4.b.b(this.f14326k.f14285d)) {
                        Log.d("Sqflite", this.f14326k.d() + "opened " + this.f14329n + " " + this.f14323h);
                    }
                    this.f14324i.a(c.A(this.f14329n, false, false));
                } catch (Exception e8) {
                    c.this.x(e8, new n4.e(this.f14327l, this.f14324i), this.f14326k);
                }
            }
        }
    }

    class g implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ l4.a f14331g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ k.d f14332h;

        g(l4.a aVar, k.d dVar) {
            this.f14331g = aVar;
            this.f14332h = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.f14294n) {
                c.this.m(this.f14331g);
            }
            this.f14332h.a(null);
        }
    }

    class h implements Runnable {

        /* renamed from: g, reason: collision with root package name */
        final /* synthetic */ l4.a f14334g;

        /* renamed from: h, reason: collision with root package name */
        final /* synthetic */ String f14335h;

        /* renamed from: i, reason: collision with root package name */
        final /* synthetic */ k.d f14336i;

        h(l4.a aVar, String str, k.d dVar) {
            this.f14334g = aVar;
            this.f14335h = str;
            this.f14336i = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (c.f14294n) {
                l4.a aVar = this.f14334g;
                if (aVar != null) {
                    c.this.m(aVar);
                }
                try {
                    if (l4.b.c(c.f14292l)) {
                        Log.d("Sqflite", "delete database " + this.f14335h);
                    }
                    l4.a.b(this.f14335h);
                } catch (Exception e8) {
                    Log.e("Sqflite", "error " + e8 + " while closing database " + c.f14296p);
                }
            }
            this.f14336i.a(null);
        }
    }

    static Map A(int i8, boolean z8, boolean z9) {
        HashMap map = new HashMap();
        map.put("id", Integer.valueOf(i8));
        if (z8) {
            map.put("recovered", Boolean.TRUE);
        }
        if (z9) {
            map.put("recoveredInTransaction", Boolean.TRUE);
        }
        return map;
    }

    private void B(Context context, i5.c cVar) {
        this.f14300g = context;
        k kVar = new k(cVar, "com.tekartik.sqflite", s.f12328b, cVar.c());
        this.f14301h = kVar;
        kVar.e(this);
    }

    private void C(j jVar, k.d dVar) {
        l4.a aVarV = v(jVar, dVar);
        if (aVarV == null) {
            return;
        }
        f14298r.post(new b(jVar, dVar, aVarV));
    }

    private void D(j jVar, k.d dVar) {
        int iIntValue = ((Integer) jVar.a("id")).intValue();
        l4.a aVarV = v(jVar, dVar);
        if (aVarV == null) {
            return;
        }
        if (l4.b.b(aVarV.f14285d)) {
            Log.d("Sqflite", aVarV.d() + "closing " + iIntValue + " " + aVarV.f14283b);
        }
        String str = aVarV.f14283b;
        synchronized (f14293m) {
            f14299s.remove(Integer.valueOf(iIntValue));
            if (aVarV.f14282a) {
                f14289i.remove(str);
            }
        }
        f14298r.post(new g(aVarV, dVar));
    }

    private void E(j jVar, k.d dVar) {
        String str = (String) jVar.a("cmd");
        HashMap map = new HashMap();
        if ("get".equals(str)) {
            int i8 = f14292l;
            if (i8 > 0) {
                map.put("logLevel", Integer.valueOf(i8));
            }
            Map<Integer, l4.a> map2 = f14299s;
            if (!map2.isEmpty()) {
                HashMap map3 = new HashMap();
                for (Map.Entry<Integer, l4.a> entry : map2.entrySet()) {
                    l4.a value = entry.getValue();
                    HashMap map4 = new HashMap();
                    map4.put("path", value.f14283b);
                    map4.put("singleInstance", Boolean.valueOf(value.f14282a));
                    int i9 = value.f14285d;
                    if (i9 > 0) {
                        map4.put("logLevel", Integer.valueOf(i9));
                    }
                    map3.put(entry.getKey().toString(), map4);
                }
                map.put("databases", map3);
            }
        }
        dVar.a(map);
    }

    private void G(j jVar, k.d dVar) {
        m4.a.f14679a = Boolean.TRUE.equals(jVar.b());
        m4.a.f14681c = m4.a.f14680b && m4.a.f14679a;
        if (!m4.a.f14679a) {
            f14292l = 0;
        } else if (m4.a.f14681c) {
            f14292l = 2;
        } else if (m4.a.f14679a) {
            f14292l = 1;
        }
        dVar.a(null);
    }

    private void H(j jVar, k.d dVar) {
        l4.a aVar;
        Map<Integer, l4.a> map;
        String str = (String) jVar.a("path");
        synchronized (f14293m) {
            if (l4.b.c(f14292l)) {
                Log.d("Sqflite", "Look for " + str + " in " + f14289i.keySet());
            }
            Map<String, Integer> map2 = f14289i;
            Integer num = map2.get(str);
            if (num == null || (aVar = (map = f14299s).get(num)) == null || !aVar.f14286e.isOpen()) {
                aVar = null;
            } else {
                if (l4.b.c(f14292l)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(aVar.d());
                    sb.append("found single instance ");
                    sb.append(aVar.f14287f ? "(in transaction) " : "");
                    sb.append(num);
                    sb.append(" ");
                    sb.append(str);
                    Log.d("Sqflite", sb.toString());
                }
                map.remove(num);
                map2.remove(str);
            }
        }
        h hVar = new h(aVar, str, dVar);
        Handler handler = f14298r;
        if (handler != null) {
            handler.post(hVar);
        } else {
            hVar.run();
        }
    }

    private void I(j jVar, k.d dVar) {
        l4.a aVarV = v(jVar, dVar);
        if (aVarV == null) {
            return;
        }
        f14298r.post(new d(aVarV, jVar, dVar));
    }

    private void K(j jVar, k.d dVar) {
        l4.a aVarV = v(jVar, dVar);
        if (aVarV == null) {
            return;
        }
        f14298r.post(new RunnableC0171c(jVar, dVar, aVarV));
    }

    private void L(j jVar, k.d dVar) {
        int i8;
        l4.a aVar;
        String str = (String) jVar.a("path");
        Boolean bool = (Boolean) jVar.a("readOnly");
        boolean z8 = z(str);
        boolean z9 = (Boolean.FALSE.equals(jVar.a("singleInstance")) || z8) ? false : true;
        if (z9) {
            synchronized (f14293m) {
                if (l4.b.c(f14292l)) {
                    Log.d("Sqflite", "Look for " + str + " in " + f14289i.keySet());
                }
                Integer num = f14289i.get(str);
                if (num != null && (aVar = f14299s.get(num)) != null) {
                    if (aVar.f14286e.isOpen()) {
                        if (l4.b.c(f14292l)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(aVar.d());
                            sb.append("re-opened single instance ");
                            sb.append(aVar.f14287f ? "(in transaction) " : "");
                            sb.append(num);
                            sb.append(" ");
                            sb.append(str);
                            Log.d("Sqflite", sb.toString());
                        }
                        dVar.a(A(num.intValue(), true, aVar.f14287f));
                        return;
                    }
                    if (l4.b.c(f14292l)) {
                        Log.d("Sqflite", aVar.d() + "single instance database of " + str + " not opened");
                    }
                }
            }
        }
        Object obj = f14293m;
        synchronized (obj) {
            i8 = f14296p + 1;
            f14296p = i8;
        }
        l4.a aVar2 = new l4.a(str, i8, z9, f14292l);
        synchronized (obj) {
            if (f14298r == null) {
                HandlerThread handlerThread = new HandlerThread("Sqflite", f14291k);
                f14297q = handlerThread;
                handlerThread.start();
                f14298r = new Handler(f14297q.getLooper());
                if (l4.b.b(aVar2.f14285d)) {
                    Log.d("Sqflite", aVar2.d() + "starting thread" + f14297q + " priority " + f14291k);
                }
            }
            if (l4.b.b(aVar2.f14285d)) {
                Log.d("Sqflite", aVar2.d() + "opened " + i8 + " " + str);
            }
            f14298r.post(new f(z8, str, dVar, bool, aVar2, jVar, z9, i8));
        }
    }

    private void N(j jVar, k.d dVar) {
        l4.a aVarV = v(jVar, dVar);
        if (aVarV == null) {
            return;
        }
        f14298r.post(new a(jVar, dVar, aVarV));
    }

    private void O(j jVar, k.d dVar) {
        l4.a aVarV = v(jVar, dVar);
        if (aVarV == null) {
            return;
        }
        f14298r.post(new e(jVar, dVar, aVarV));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean P(l4.a aVar, n4.f fVar) throws Throwable {
        l4.d dVarD = fVar.d();
        ArrayList arrayList = new ArrayList();
        if (l4.b.b(aVar.f14285d)) {
            Log.d("Sqflite", aVar.d() + dVarD);
        }
        boolean z8 = f14290j;
        Cursor cursor = null;
        Object map = null;
        cursor = null;
        try {
            try {
                l4.d dVarI = dVarD.i();
                Cursor cursorRawQuery = aVar.c().rawQuery(dVarI.e(), dVarI.b());
                ArrayList arrayList2 = null;
                int columnCount = 0;
                while (cursorRawQuery.moveToNext()) {
                    try {
                        if (z8) {
                            Map<String, Object> mapO = o(cursorRawQuery);
                            if (l4.b.b(aVar.f14285d)) {
                                Log.d("Sqflite", aVar.d() + Q(mapO));
                            }
                            arrayList.add(mapO);
                        } else {
                            if (map == null) {
                                ArrayList arrayList3 = new ArrayList();
                                HashMap map2 = new HashMap();
                                columnCount = cursorRawQuery.getColumnCount();
                                map2.put("columns", Arrays.asList(cursorRawQuery.getColumnNames()));
                                map2.put("rows", arrayList3);
                                arrayList2 = arrayList3;
                                map = map2;
                            }
                            arrayList2.add(n(cursorRawQuery, columnCount));
                        }
                    } catch (Exception e8) {
                        e = e8;
                        cursor = cursorRawQuery;
                        x(e, fVar, aVar);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (z8) {
                    fVar.a(arrayList);
                } else {
                    if (map == null) {
                        map = new HashMap();
                    }
                    fVar.a(map);
                }
                cursorRawQuery.close();
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    private static String Q(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof byte[])) {
            return obj instanceof Map ? t((Map) obj).toString() : obj.toString();
        }
        ArrayList arrayList = new ArrayList();
        for (byte b8 : (byte[]) obj) {
            arrayList.add(Integer.valueOf(b8));
        }
        return arrayList.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R(l4.a aVar, n4.f fVar) throws Throwable {
        if (!s(aVar, fVar)) {
            return false;
        }
        Cursor cursor = null;
        if (fVar.e()) {
            fVar.a(null);
            return true;
        }
        try {
            try {
                Cursor cursorRawQuery = aVar.f().rawQuery("SELECT changes()", null);
                if (cursorRawQuery != null) {
                    try {
                        if (cursorRawQuery.getCount() > 0 && cursorRawQuery.moveToFirst()) {
                            int i8 = cursorRawQuery.getInt(0);
                            if (l4.b.b(aVar.f14285d)) {
                                Log.d("Sqflite", aVar.d() + "changed " + i8);
                            }
                            fVar.a(Integer.valueOf(i8));
                            cursorRawQuery.close();
                            return true;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        cursor = cursorRawQuery;
                        x(e, fVar, aVar);
                        if (cursor != null) {
                            cursor.close();
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                Log.e("Sqflite", aVar.d() + "fail to read changes for Update/Delete");
                fVar.a(null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(l4.a aVar) {
        try {
            if (l4.b.b(aVar.f14285d)) {
                Log.d("Sqflite", aVar.d() + "closing database " + f14297q);
            }
            aVar.a();
        } catch (Exception e8) {
            Log.e("Sqflite", "error " + e8 + " while closing database " + f14296p);
        }
        synchronized (f14293m) {
            if (f14299s.isEmpty() && f14298r != null) {
                if (l4.b.b(aVar.f14285d)) {
                    Log.d("Sqflite", aVar.d() + "stopping thread" + f14297q);
                }
                f14297q.quit();
                f14297q = null;
                f14298r = null;
            }
        }
    }

    private static List<Object> n(Cursor cursor, int i8) {
        ArrayList arrayList = new ArrayList(i8);
        for (int i9 = 0; i9 < i8; i9++) {
            Object objP = p(cursor, i9);
            if (m4.a.f14681c) {
                String name = objP != null ? objP.getClass().isArray() ? "array(" + objP.getClass().getComponentType().getName() + ")" : objP.getClass().getName() : null;
                StringBuilder sb = new StringBuilder();
                sb.append("column ");
                sb.append(i9);
                sb.append(" ");
                sb.append(cursor.getType(i9));
                sb.append(": ");
                sb.append(objP);
                sb.append(name == null ? "" : " (" + name + ")");
                Log.d("Sqflite", sb.toString());
            }
            arrayList.add(objP);
        }
        return arrayList;
    }

    private static Map<String, Object> o(Cursor cursor) {
        String str;
        Object objValueOf;
        HashMap map = new HashMap();
        String[] columnNames = cursor.getColumnNames();
        int length = columnNames.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (m4.a.f14681c) {
                Log.d("Sqflite", "column " + i8 + " " + cursor.getType(i8));
            }
            int type = cursor.getType(i8);
            if (type == 0) {
                str = columnNames[i8];
                objValueOf = null;
            } else if (type == 1) {
                str = columnNames[i8];
                objValueOf = Long.valueOf(cursor.getLong(i8));
            } else if (type == 2) {
                str = columnNames[i8];
                objValueOf = Double.valueOf(cursor.getDouble(i8));
            } else if (type != 3) {
                if (type == 4) {
                    map.put(columnNames[i8], cursor.getBlob(i8));
                }
            } else {
                str = columnNames[i8];
                objValueOf = cursor.getString(i8);
            }
            map.put(str, objValueOf);
        }
        return map;
    }

    private static Object p(Cursor cursor, int i8) {
        int type = cursor.getType(i8);
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i8));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i8));
        }
        if (type == 3) {
            return cursor.getString(i8);
        }
        if (type != 4) {
            return null;
        }
        return cursor.getBlob(i8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean q(l4.a aVar, n4.f fVar) {
        if (!s(aVar, fVar)) {
            return false;
        }
        fVar.a(null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public l4.a r(l4.a aVar, j jVar, k.d dVar) {
        if (s(aVar, new n4.d(dVar, w(jVar), (Boolean) jVar.a("inTransaction")))) {
            return aVar;
        }
        return null;
    }

    private boolean s(l4.a aVar, n4.f fVar) {
        l4.d dVarD = fVar.d();
        if (l4.b.b(aVar.f14285d)) {
            Log.d("Sqflite", aVar.d() + dVarD);
        }
        Boolean boolF = fVar.f();
        try {
            try {
                aVar.f().execSQL(dVarD.e(), dVarD.f());
                if (Boolean.TRUE.equals(boolF)) {
                    aVar.f14287f = true;
                }
                if (Boolean.FALSE.equals(boolF)) {
                    aVar.f14287f = false;
                }
                return true;
            } catch (Exception e8) {
                x(e8, fVar, aVar);
                if (Boolean.FALSE.equals(boolF)) {
                    aVar.f14287f = false;
                }
                return false;
            }
        } catch (Throwable th) {
            if (Boolean.FALSE.equals(boolF)) {
                aVar.f14287f = false;
            }
            throw th;
        }
    }

    private static Map<String, Object> t(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            map2.put(Q(entry.getKey()), value instanceof Map ? t((Map) value) : Q(value));
        }
        return map2;
    }

    private l4.a u(int i8) {
        return f14299s.get(Integer.valueOf(i8));
    }

    private l4.a v(j jVar, k.d dVar) {
        int iIntValue = ((Integer) jVar.a("id")).intValue();
        l4.a aVarU = u(iIntValue);
        if (aVarU != null) {
            return aVarU;
        }
        dVar.b("sqlite_error", "database_closed " + iIntValue, null);
        return null;
    }

    private l4.d w(j jVar) {
        return new l4.d((String) jVar.a("sql"), (List) jVar.a("arguments"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(Exception exc, n4.f fVar, l4.a aVar) {
        String message;
        Map<String, Object> mapA;
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            message = "open_failed " + aVar.f14283b;
            mapA = null;
        } else {
            boolean z8 = exc instanceof SQLException;
            message = exc.getMessage();
            mapA = n4.h.a(fVar);
        }
        fVar.b("sqlite_error", message, mapA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(l4.a r10, n4.f r11) throws java.lang.Throwable {
        /*
            r9 = this;
            boolean r0 = r9.s(r10, r11)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            boolean r0 = r11.e()
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L14
            r11.a(r2)
            return r3
        L14:
            java.lang.String r0 = "SELECT changes(), last_insert_rowid()"
            android.database.sqlite.SQLiteDatabase r4 = r10.f()     // Catch: java.lang.Throwable -> Lbc java.lang.Exception -> Lbe
            android.database.Cursor r0 = r4.rawQuery(r0, r2)     // Catch: java.lang.Throwable -> Lbc java.lang.Exception -> Lbe
            java.lang.String r4 = "Sqflite"
            if (r0 == 0) goto L9b
            int r5 = r0.getCount()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r5 <= 0) goto L9b
            boolean r5 = r0.moveToFirst()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r5 == 0) goto L9b
            int r5 = r0.getInt(r1)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r5 != 0) goto L67
            int r5 = r10.f14285d     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            boolean r5 = l4.b.b(r5)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r5 == 0) goto L60
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r5.<init>()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r6 = r10.d()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r5.append(r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r6 = "no changes (id was "
            r5.append(r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            long r6 = r0.getLong(r3)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r5.append(r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r6 = ")"
            r5.append(r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            android.util.Log.d(r4, r5)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
        L60:
            r11.a(r2)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r0.close()
            return r3
        L67:
            long r5 = r0.getLong(r3)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            int r2 = r10.f14285d     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            boolean r2 = l4.b.b(r2)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r2 == 0) goto L8e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r2.<init>()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r7 = r10.d()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r2.append(r7)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r7 = "inserted "
            r2.append(r7)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r2.append(r5)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            android.util.Log.d(r4, r2)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
        L8e:
            java.lang.Long r2 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r11.a(r2)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r0.close()
            return r3
        L99:
            r2 = move-exception
            goto Lc2
        L9b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r5.<init>()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r6 = r10.d()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r5.append(r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r6 = "fail to read changes for Insert"
            r5.append(r6)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            android.util.Log.e(r4, r5)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            r11.a(r2)     // Catch: java.lang.Exception -> L99 java.lang.Throwable -> Lcb
            if (r0 == 0) goto Lbb
            r0.close()
        Lbb:
            return r3
        Lbc:
            r10 = move-exception
            goto Lcd
        Lbe:
            r0 = move-exception
            r8 = r2
            r2 = r0
            r0 = r8
        Lc2:
            r9.x(r2, r11, r10)     // Catch: java.lang.Throwable -> Lcb
            if (r0 == 0) goto Lca
            r0.close()
        Lca:
            return r1
        Lcb:
            r10 = move-exception
            r2 = r0
        Lcd:
            if (r2 == 0) goto Ld2
            r2.close()
        Ld2:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.c.y(l4.a, n4.f):boolean");
    }

    static boolean z(String str) {
        return str == null || str.equals(":memory:");
    }

    @Override // i5.k.c
    public void F(j jVar, k.d dVar) {
        String str = jVar.f12313a;
        str.hashCode();
        switch (str) {
            case "execute":
                I(jVar, dVar);
                break;
            case "closeDatabase":
                D(jVar, dVar);
                break;
            case "options":
                M(jVar, dVar);
                break;
            case "insert":
                K(jVar, dVar);
                break;
            case "update":
                O(jVar, dVar);
                break;
            case "deleteDatabase":
                H(jVar, dVar);
                break;
            case "debugMode":
                G(jVar, dVar);
                break;
            case "openDatabase":
                L(jVar, dVar);
                break;
            case "batch":
                C(jVar, dVar);
                break;
            case "debug":
                E(jVar, dVar);
                break;
            case "query":
                N(jVar, dVar);
                break;
            case "getPlatformVersion":
                dVar.a("Android " + Build.VERSION.RELEASE);
                break;
            case "getDatabasesPath":
                J(jVar, dVar);
                break;
            default:
                dVar.c();
                break;
        }
    }

    void J(j jVar, k.d dVar) {
        if (f14295o == null) {
            f14295o = this.f14300g.getDatabasePath("tekartik_sqflite.db").getParent();
        }
        dVar.a(f14295o);
    }

    void M(j jVar, k.d dVar) {
        Object objA = jVar.a("queryAsMapList");
        if (objA != null) {
            f14290j = Boolean.TRUE.equals(objA);
        }
        Object objA2 = jVar.a("androidThreadPriority");
        if (objA2 != null) {
            f14291k = ((Integer) objA2).intValue();
        }
        Integer numA = l4.b.a(jVar);
        if (numA != null) {
            f14292l = numA.intValue();
        }
        dVar.a(null);
    }

    @Override // a5.a
    public void c(a.b bVar) {
        B(bVar.a(), bVar.b());
    }

    @Override // a5.a
    public void j(a.b bVar) {
        this.f14300g = null;
        this.f14301h.e(null);
        this.f14301h = null;
    }
}
