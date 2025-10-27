package t3;

import com.pushpole.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import t3.h;

/* loaded from: classes.dex */
public final class n extends o {
    public boolean A;
    public boolean B;
    public boolean C;
    public String D;

    /* renamed from: e, reason: collision with root package name */
    public String f16555e;

    /* renamed from: f, reason: collision with root package name */
    public String f16556f;

    /* renamed from: g, reason: collision with root package name */
    public String f16557g;

    /* renamed from: h, reason: collision with root package name */
    public String f16558h;

    /* renamed from: i, reason: collision with root package name */
    public String f16559i;

    /* renamed from: j, reason: collision with root package name */
    public com.pushpole.sdk.a.a f16560j;

    /* renamed from: k, reason: collision with root package name */
    public int f16561k;

    /* renamed from: l, reason: collision with root package name */
    public String f16562l;

    /* renamed from: m, reason: collision with root package name */
    public String f16563m;

    /* renamed from: n, reason: collision with root package name */
    public String f16564n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f16565o;

    /* renamed from: p, reason: collision with root package name */
    public int f16566p;

    /* renamed from: q, reason: collision with root package name */
    public int f16567q;

    /* renamed from: r, reason: collision with root package name */
    public int f16568r;

    /* renamed from: s, reason: collision with root package name */
    public List<a> f16569s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f16570t;

    /* renamed from: u, reason: collision with root package name */
    public String f16571u;

    /* renamed from: v, reason: collision with root package name */
    public String f16572v;

    /* renamed from: w, reason: collision with root package name */
    public g4.j f16573w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f16574x;

    /* renamed from: y, reason: collision with root package name */
    public String f16575y;

    /* renamed from: z, reason: collision with root package name */
    public String f16576z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public com.pushpole.sdk.a.a f16577a;

        /* renamed from: b, reason: collision with root package name */
        public String f16578b;

        /* renamed from: c, reason: collision with root package name */
        public String f16579c;

        /* renamed from: d, reason: collision with root package name */
        int f16580d;

        /* renamed from: e, reason: collision with root package name */
        public int f16581e;

        public final g4.j a() {
            g4.j jVar = new g4.j();
            jVar.n(Constants.a("u\u0087\u0081r|w"), this.f16581e);
            jVar.n(Constants.a("u\u0087\u0081r|w"), this.f16580d);
            jVar.put(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), this.f16578b);
            jVar.put(Constants.a("u\u0087\u0081r|v\u0082\u0081"), this.f16579c);
            if (this.f16577a != null) {
                jVar.put(Constants.a("u\u0087\u0081rtv\u0087|\u0082\u0081"), this.f16577a.c());
            }
            return jVar;
        }
    }

    public static class b extends i {

        /* renamed from: a, reason: collision with root package name */
        public static final com.pushpole.sdk.a.c f16582a = com.pushpole.sdk.a.c.APP;

        final class a implements Comparator<Object> {
            a() {
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int i8 = ((a) obj).f16580d;
                int i9 = ((a) obj2).f16580d;
                if (i8 > i9) {
                    return -1;
                }
                return i8 < i9 ? 1 : 0;
            }
        }

        /* renamed from: t3.n$b$b, reason: collision with other inner class name */
        public static class C0200b {
            public static List<a> a(g4.j jVar, g4.d dVar) {
                String str;
                ArrayList arrayList = new ArrayList();
                for (int i8 = 0; i8 < dVar.size(); i8++) {
                    g4.j jVarJ = dVar.j(i8);
                    a aVar = new a();
                    aVar.f16578b = jVarJ.h(Constants.a("u\u0087\u0081rv\u0082\u0081\u0087x\u0081\u0087"), null);
                    aVar.f16580d = jVarJ.c(Constants.a("u\u0087\u0081r|w"), 0);
                    aVar.f16581e = jVarJ.c(Constants.a("u\u0087\u0081r|w"), 0);
                    aVar.f16579c = jVarJ.h(Constants.a("u\u0087\u0081r|v\u0082\u0081"), null);
                    aVar.f16577a = b.e(jVarJ.f(Constants.a("u\u0087\u0081rtv\u0087|\u0082\u0081"), null), jVar);
                    String str2 = aVar.f16579c;
                    if ((str2 != null && !str2.isEmpty()) || ((str = aVar.f16578b) != null && !str.isEmpty())) {
                        arrayList.add(aVar);
                    }
                }
                return arrayList;
            }
        }

        private static g4.d d(g4.d dVar) {
            if (dVar == null) {
                return null;
            }
            g4.d dVar2 = new g4.d();
            for (int i8 = 0; i8 < dVar.size(); i8++) {
                g4.j jVarJ = dVar.j(i8);
                if (com.pushpole.sdk.a.c.a(jVarJ.f(Constants.a("u\u0087\u0081rtv\u0087|\u0082\u0081"), null).h(Constants.a("tv\u0087|\u0082\u0081r\u0087\u008c\u0083x"), null)) != com.pushpole.sdk.a.c.DIALOG) {
                    dVar2.add(jVarJ);
                }
            }
            return dVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static com.pushpole.sdk.a.a e(g4.j jVar, g4.j jVar2) {
            String str;
            String strA;
            g4.d dVarQ;
            if (jVar == null) {
                return null;
            }
            com.pushpole.sdk.a.c cVarA = com.pushpole.sdk.a.c.a(jVar.h(Constants.a("tv\u0087|\u0082\u0081r\u0087\u008c\u0083x"), null));
            if (cVarA == null) {
                cVarA = f16582a;
            }
            if (cVarA.f10820m) {
                if (jVar2.h(Constants.a("wr\u0087|\u0087\u007fx"), null) == null || jVar2.h(Constants.a("wrv\u0082\u0081\u0087x\u0081\u0087"), null) == null) {
                    jVar.put(Constants.a("\u0087|\u0087\u007fx"), jVar2.h(Constants.a("\u0087|\u0087\u007fx"), null));
                    jVar.put(Constants.a("u|zr\u0087|\u0087\u007fx"), jVar2.h(Constants.a("u|zr\u0087|\u0087\u007fx"), null));
                    jVar.put(Constants.a("v\u0082\u0081\u0087x\u0081\u0087"), jVar2.h(Constants.a("v\u0082\u0081\u0087x\u0081\u0087"), null));
                    jVar.put(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), jVar2.h(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), null));
                    jVar.put(Constants.a("\u0086\u0088\u0080\u0080t\u0085\u008c"), jVar2.h(Constants.a("\u0086\u0088\u0080\u0080t\u0085\u008c"), null));
                    jVar.put(Constants.a("|\u0080tzx"), jVar2.h(Constants.a("|\u0080tzx"), null));
                    jVar.put(Constants.a("|v\u0082\u0081"), jVar2.h(Constants.a("|v\u0082\u0081"), null));
                    str = "u|zr|v\u0082\u0081";
                } else {
                    jVar.put(Constants.a("wr\u0087|\u0087\u007fx"), jVar2.h(Constants.a("wr\u0087|\u0087\u007fx"), null));
                    jVar.put(Constants.a("wru|zr\u0087|\u0087\u007fx"), jVar2.h(Constants.a("wru|zr\u0087|\u0087\u007fx"), null));
                    jVar.put(Constants.a("wrv\u0082\u0081\u0087x\u0081\u0087"), jVar2.h(Constants.a("wrv\u0082\u0081\u0087x\u0081\u0087"), null));
                    jVar.put(Constants.a("wru|zrv\u0082\u0081\u0087x\u0081\u0087"), jVar2.h(Constants.a("wru|zrv\u0082\u0081\u0087x\u0081\u0087"), null));
                    jVar.put(Constants.a("wr\u0086\u0088\u0080\u0080t\u0085\u008c"), jVar2.h(Constants.a("wr\u0086\u0088\u0080\u0080t\u0085\u008c"), null));
                    jVar.put(Constants.a("wr|\u0080tzx"), jVar2.h(Constants.a("wr|\u0080tzx"), null));
                    jVar.put(Constants.a("wr|v\u0082\u0081"), jVar2.h(Constants.a("wr|v\u0082\u0081"), null));
                    str = "wru|zr|v\u0082\u0081";
                }
                jVar.put(Constants.a(str), jVar2.h(Constants.a(str), null));
                jVar.put(Constants.a("w|t\u007f\u0082zr|\u0081D"), jVar2.h(Constants.a("w|t\u007f\u0082zr|\u0081D"), ""));
                jVar.put(Constants.a("w|t\u007f\u0082zr|\u0081E"), jVar2.h(Constants.a("w|t\u007f\u0082zr|\u0081E"), ""));
                jVar.put(Constants.a("\u0082\u0085|zr\u0080\u0086zr|w"), jVar2.h(Constants.a("\u0080x\u0086\u0086tzxr|w"), ""));
                if (cVarA != com.pushpole.sdk.a.c.DIALOG) {
                    strA = Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086");
                    dVarQ = jVar2.q(Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086"));
                } else if (jVar2.q(Constants.a("wru\u0088\u0087\u0087\u0082\u0081\u0086")) != null) {
                    jVar.put(Constants.a("wru\u0088\u0087\u0087\u0082\u0081\u0086"), d(jVar2.q(Constants.a("wru\u0088\u0087\u0087\u0082\u0081\u0086"))));
                } else {
                    strA = Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086");
                    dVarQ = d(jVar2.q(Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086")));
                }
                jVar.put(strA, dVarQ);
            }
            return cVarA.f10818k.a(jVar);
        }

        @Override // t3.i
        public final h a(g4.j jVar) {
            n nVar = new n();
            i.b(nVar, jVar);
            nVar.f16555e = jVar.h(Constants.a("\u0087|\u0087\u007fx"), null);
            nVar.f16556f = jVar.h(Constants.a("v\u0082\u0081\u0087x\u0081\u0087"), null);
            nVar.f16557g = jVar.h(Constants.a("u|zr\u0087|\u0087\u007fx"), null);
            nVar.f16558h = jVar.h(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), null);
            nVar.f16559i = jVar.h(Constants.a("\u0086\u0088\u0080\u0080t\u0085\u008c"), null);
            String str = nVar.f16558h;
            if (str == null || str.isEmpty()) {
                nVar.f16558h = nVar.f16556f;
            }
            try {
                nVar.f16561k = Integer.parseInt(jVar.h(Constants.a("\u0083\u0085|\u0082\u0085|\u0087\u008c"), null));
            } catch (NumberFormatException unused) {
                nVar.f16561k = 2;
            }
            nVar.f16562l = jVar.h(Constants.a("|\u0080tzx"), null);
            nVar.f16563m = jVar.h(Constants.a("|v\u0082\u0081"), null);
            nVar.f16564n = jVar.h(Constants.a("u|zr|v\u0082\u0081"), null);
            nVar.f16565o = Boolean.parseBoolean(jVar.h(Constants.a("\u0088\u0086xr\u0083\u0088\u0086{xr\u0080|\u0081|r|v\u0082\u0081"), "false"));
            nVar.f16560j = e(jVar.f(Constants.a("tv\u0087|\u0082\u0081"), null), jVar);
            try {
                nVar.f16566p = Integer.parseInt(jVar.h(Constants.a("\u007fxwrv\u0082\u007f\u0082\u0085"), null));
            } catch (NumberFormatException unused2) {
                nVar.f16566p = 0;
            }
            try {
                nVar.f16568r = Integer.parseInt(jVar.h(Constants.a("\u007fxwr\u0082yy"), null));
            } catch (NumberFormatException unused3) {
                nVar.f16568r = 1000;
            }
            try {
                nVar.f16567q = Integer.parseInt(jVar.h(Constants.a("\u007fxwr\u0082\u0081"), null));
            } catch (NumberFormatException unused4) {
                nVar.f16567q = 500;
            }
            nVar.f16570t = Boolean.parseBoolean(jVar.h(Constants.a("\u008at~xr\u0086v\u0085xx\u0081"), "false"));
            nVar.f16571u = jVar.h(Constants.a("\u0087|v~x\u0085"), null);
            nVar.f16573w = jVar.f(Constants.a(Constants.F_CUSTOM_CONTENT), null);
            nVar.f16574x = jVar.k(Constants.a("\u0086{\u0082\u008art\u0083\u0083"), true);
            nVar.f16576z = jVar.h(Constants.a("\u0081\u0082\u0087|yr|v\u0082\u0081"), null);
            nVar.A = jVar.k(Constants.a("\u0083x\u0085\u0080t\u0081x\u0081\u0087"), false);
            nVar.f16575y = jVar.h(Constants.a("uzr\u0088\u0085\u007f"), null);
            nVar.B = jVar.k(Constants.a("y\u0082\u0085vxr\u0083\u0088u\u007f|\u0086{"), false);
            nVar.D = jVar.h(Constants.a("\u0081\u0082\u0087|yrv{t\u0081\u0081x\u007fr|w"), null);
            g4.d dVarQ = jVar.q(Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086"));
            if (dVarQ != null) {
                new C0200b();
                List<a> listA = C0200b.a(jVar, dVarQ);
                nVar.f16569s = listA;
                Collections.sort(listA, new a());
            }
            nVar.f16572v = jVar.h(Constants.a("\u0086\u0082\u0088\u0081wr\u0088\u0085\u007f"), "");
            return nVar;
        }
    }

    @Override // t3.h, s3.a
    public final g4.j b() {
        g4.j jVarB = super.b();
        jVarB.put(Constants.a("\u0087|\u0087\u007fx"), this.f16555e);
        jVarB.put(Constants.a("v\u0082\u0081\u0087x\u0081\u0087"), this.f16556f);
        jVarB.put(Constants.a("u|zr\u0087|\u0087\u007fx"), this.f16557g);
        jVarB.put(Constants.a("u|zrv\u0082\u0081\u0087x\u0081\u0087"), this.f16558h);
        jVarB.put(Constants.a("\u0086\u0088\u0080\u0080t\u0085\u008c"), this.f16559i);
        if (this.f16560j != null) {
            jVarB.put(Constants.a("tv\u0087|\u0082\u0081"), this.f16560j.c());
        }
        jVarB.put(Constants.a("\u0083\u0085|\u0082\u0085|\u0087\u008c"), String.valueOf(this.f16561k));
        jVarB.put(Constants.a("|v\u0082\u0081"), this.f16563m);
        jVarB.put(Constants.a("|\u0080tzx"), this.f16562l);
        jVarB.put(Constants.a("u|zr|v\u0082\u0081"), this.f16564n);
        jVarB.put(Constants.a("\u007fxwrv\u0082\u007f\u0082\u0085"), String.valueOf(this.f16566p));
        jVarB.put(Constants.a("\u007fxwr\u0082\u0081"), String.valueOf(this.f16567q));
        jVarB.put(Constants.a("\u007fxwr\u0082yy"), String.valueOf(this.f16568r));
        jVarB.put(Constants.a("\u0088\u0086xr\u0083\u0088\u0086{xr\u0080|\u0081|r|v\u0082\u0081"), String.valueOf(this.f16565o));
        jVarB.put(Constants.a("\u008at~xr\u0086v\u0085xx\u0081"), String.valueOf(this.f16570t));
        jVarB.put(Constants.a("\u0087|v~x\u0085"), this.f16571u);
        jVarB.put(Constants.a(Constants.F_CUSTOM_CONTENT), this.f16573w);
        jVarB.put(Constants.a("\u0086{\u0082\u008art\u0083\u0083"), String.valueOf(this.f16574x));
        jVarB.put(Constants.a("uzr\u0088\u0085\u007f"), this.f16575y);
        jVarB.put(Constants.a("\u0081\u0082\u0087|yrv{t\u0081\u0081x\u007fr|w"), this.D);
        if (this.f16569s != null) {
            g4.d dVar = new g4.d();
            Iterator<a> it = this.f16569s.iterator();
            while (it.hasNext()) {
                dVar.add(it.next().a());
            }
            jVarB.put(Constants.a("u\u0088\u0087\u0087\u0082\u0081\u0086"), dVar);
        }
        return jVarB;
    }

    @Override // t3.h
    public final h.a c() {
        return h.a.NOTIFICATION;
    }

    public final boolean i() {
        String str = this.f16572v;
        return str != null && g4.o.b(str);
    }
}
