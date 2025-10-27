package n2;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.google.common.collect.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import p2.m0;
import u1.w0;
import v0.i;

/* loaded from: classes.dex */
public class a0 implements v0.i {
    public static final a0 G;

    @Deprecated
    public static final a0 H;

    @Deprecated
    public static final i.a<a0> I;
    public final int A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final com.google.common.collect.r<w0, y> E;
    public final com.google.common.collect.s<Integer> F;

    /* renamed from: g, reason: collision with root package name */
    public final int f14862g;

    /* renamed from: h, reason: collision with root package name */
    public final int f14863h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14864i;

    /* renamed from: j, reason: collision with root package name */
    public final int f14865j;

    /* renamed from: k, reason: collision with root package name */
    public final int f14866k;

    /* renamed from: l, reason: collision with root package name */
    public final int f14867l;

    /* renamed from: m, reason: collision with root package name */
    public final int f14868m;

    /* renamed from: n, reason: collision with root package name */
    public final int f14869n;

    /* renamed from: o, reason: collision with root package name */
    public final int f14870o;

    /* renamed from: p, reason: collision with root package name */
    public final int f14871p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f14872q;

    /* renamed from: r, reason: collision with root package name */
    public final com.google.common.collect.q<String> f14873r;

    /* renamed from: s, reason: collision with root package name */
    public final int f14874s;

    /* renamed from: t, reason: collision with root package name */
    public final com.google.common.collect.q<String> f14875t;

    /* renamed from: u, reason: collision with root package name */
    public final int f14876u;

    /* renamed from: v, reason: collision with root package name */
    public final int f14877v;

    /* renamed from: w, reason: collision with root package name */
    public final int f14878w;

    /* renamed from: x, reason: collision with root package name */
    public final com.google.common.collect.q<String> f14879x;

    /* renamed from: y, reason: collision with root package name */
    public final com.google.common.collect.q<String> f14880y;

    /* renamed from: z, reason: collision with root package name */
    public final int f14881z;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private int f14882a;

        /* renamed from: b, reason: collision with root package name */
        private int f14883b;

        /* renamed from: c, reason: collision with root package name */
        private int f14884c;

        /* renamed from: d, reason: collision with root package name */
        private int f14885d;

        /* renamed from: e, reason: collision with root package name */
        private int f14886e;

        /* renamed from: f, reason: collision with root package name */
        private int f14887f;

        /* renamed from: g, reason: collision with root package name */
        private int f14888g;

        /* renamed from: h, reason: collision with root package name */
        private int f14889h;

        /* renamed from: i, reason: collision with root package name */
        private int f14890i;

        /* renamed from: j, reason: collision with root package name */
        private int f14891j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f14892k;

        /* renamed from: l, reason: collision with root package name */
        private com.google.common.collect.q<String> f14893l;

        /* renamed from: m, reason: collision with root package name */
        private int f14894m;

        /* renamed from: n, reason: collision with root package name */
        private com.google.common.collect.q<String> f14895n;

        /* renamed from: o, reason: collision with root package name */
        private int f14896o;

        /* renamed from: p, reason: collision with root package name */
        private int f14897p;

        /* renamed from: q, reason: collision with root package name */
        private int f14898q;

        /* renamed from: r, reason: collision with root package name */
        private com.google.common.collect.q<String> f14899r;

        /* renamed from: s, reason: collision with root package name */
        private com.google.common.collect.q<String> f14900s;

        /* renamed from: t, reason: collision with root package name */
        private int f14901t;

        /* renamed from: u, reason: collision with root package name */
        private int f14902u;

        /* renamed from: v, reason: collision with root package name */
        private boolean f14903v;

        /* renamed from: w, reason: collision with root package name */
        private boolean f14904w;

        /* renamed from: x, reason: collision with root package name */
        private boolean f14905x;

        /* renamed from: y, reason: collision with root package name */
        private HashMap<w0, y> f14906y;

        /* renamed from: z, reason: collision with root package name */
        private HashSet<Integer> f14907z;

        @Deprecated
        public a() {
            this.f14882a = Integer.MAX_VALUE;
            this.f14883b = Integer.MAX_VALUE;
            this.f14884c = Integer.MAX_VALUE;
            this.f14885d = Integer.MAX_VALUE;
            this.f14890i = Integer.MAX_VALUE;
            this.f14891j = Integer.MAX_VALUE;
            this.f14892k = true;
            this.f14893l = com.google.common.collect.q.r();
            this.f14894m = 0;
            this.f14895n = com.google.common.collect.q.r();
            this.f14896o = 0;
            this.f14897p = Integer.MAX_VALUE;
            this.f14898q = Integer.MAX_VALUE;
            this.f14899r = com.google.common.collect.q.r();
            this.f14900s = com.google.common.collect.q.r();
            this.f14901t = 0;
            this.f14902u = 0;
            this.f14903v = false;
            this.f14904w = false;
            this.f14905x = false;
            this.f14906y = new HashMap<>();
            this.f14907z = new HashSet<>();
        }

        public a(Context context) {
            this();
            E(context);
            H(context, true);
        }

        /* JADX WARN: Multi-variable type inference failed */
        protected a(Bundle bundle) {
            String strB = a0.b(6);
            a0 a0Var = a0.G;
            this.f14882a = bundle.getInt(strB, a0Var.f14862g);
            this.f14883b = bundle.getInt(a0.b(7), a0Var.f14863h);
            this.f14884c = bundle.getInt(a0.b(8), a0Var.f14864i);
            this.f14885d = bundle.getInt(a0.b(9), a0Var.f14865j);
            this.f14886e = bundle.getInt(a0.b(10), a0Var.f14866k);
            this.f14887f = bundle.getInt(a0.b(11), a0Var.f14867l);
            this.f14888g = bundle.getInt(a0.b(12), a0Var.f14868m);
            this.f14889h = bundle.getInt(a0.b(13), a0Var.f14869n);
            this.f14890i = bundle.getInt(a0.b(14), a0Var.f14870o);
            this.f14891j = bundle.getInt(a0.b(15), a0Var.f14871p);
            this.f14892k = bundle.getBoolean(a0.b(16), a0Var.f14872q);
            this.f14893l = com.google.common.collect.q.o((String[]) s2.g.a(bundle.getStringArray(a0.b(17)), new String[0]));
            this.f14894m = bundle.getInt(a0.b(25), a0Var.f14874s);
            this.f14895n = C((String[]) s2.g.a(bundle.getStringArray(a0.b(1)), new String[0]));
            this.f14896o = bundle.getInt(a0.b(2), a0Var.f14876u);
            this.f14897p = bundle.getInt(a0.b(18), a0Var.f14877v);
            this.f14898q = bundle.getInt(a0.b(19), a0Var.f14878w);
            this.f14899r = com.google.common.collect.q.o((String[]) s2.g.a(bundle.getStringArray(a0.b(20)), new String[0]));
            this.f14900s = C((String[]) s2.g.a(bundle.getStringArray(a0.b(3)), new String[0]));
            this.f14901t = bundle.getInt(a0.b(4), a0Var.f14881z);
            this.f14902u = bundle.getInt(a0.b(26), a0Var.A);
            this.f14903v = bundle.getBoolean(a0.b(5), a0Var.B);
            this.f14904w = bundle.getBoolean(a0.b(21), a0Var.C);
            this.f14905x = bundle.getBoolean(a0.b(22), a0Var.D);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(a0.b(23));
            com.google.common.collect.q qVarR = parcelableArrayList == null ? com.google.common.collect.q.r() : p2.c.b(y.f15020i, parcelableArrayList);
            this.f14906y = new HashMap<>();
            for (int i8 = 0; i8 < qVarR.size(); i8++) {
                y yVar = (y) qVarR.get(i8);
                this.f14906y.put(yVar.f15021g, yVar);
            }
            int[] iArr = (int[]) s2.g.a(bundle.getIntArray(a0.b(24)), new int[0]);
            this.f14907z = new HashSet<>();
            for (int i9 : iArr) {
                this.f14907z.add(Integer.valueOf(i9));
            }
        }

        protected a(a0 a0Var) {
            B(a0Var);
        }

        private void B(a0 a0Var) {
            this.f14882a = a0Var.f14862g;
            this.f14883b = a0Var.f14863h;
            this.f14884c = a0Var.f14864i;
            this.f14885d = a0Var.f14865j;
            this.f14886e = a0Var.f14866k;
            this.f14887f = a0Var.f14867l;
            this.f14888g = a0Var.f14868m;
            this.f14889h = a0Var.f14869n;
            this.f14890i = a0Var.f14870o;
            this.f14891j = a0Var.f14871p;
            this.f14892k = a0Var.f14872q;
            this.f14893l = a0Var.f14873r;
            this.f14894m = a0Var.f14874s;
            this.f14895n = a0Var.f14875t;
            this.f14896o = a0Var.f14876u;
            this.f14897p = a0Var.f14877v;
            this.f14898q = a0Var.f14878w;
            this.f14899r = a0Var.f14879x;
            this.f14900s = a0Var.f14880y;
            this.f14901t = a0Var.f14881z;
            this.f14902u = a0Var.A;
            this.f14903v = a0Var.B;
            this.f14904w = a0Var.C;
            this.f14905x = a0Var.D;
            this.f14907z = new HashSet<>(a0Var.F);
            this.f14906y = new HashMap<>(a0Var.E);
        }

        private static com.google.common.collect.q<String> C(String[] strArr) {
            q.a aVarL = com.google.common.collect.q.l();
            for (String str : (String[]) p2.a.e(strArr)) {
                aVarL.a(m0.D0((String) p2.a.e(str)));
            }
            return aVarL.h();
        }

        private void F(Context context) {
            CaptioningManager captioningManager;
            if ((m0.f15859a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f14901t = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f14900s = com.google.common.collect.q.s(m0.X(locale));
                }
            }
        }

        public a0 A() {
            return new a0(this);
        }

        protected a D(a0 a0Var) {
            B(a0Var);
            return this;
        }

        public a E(Context context) {
            if (m0.f15859a >= 19) {
                F(context);
            }
            return this;
        }

        public a G(int i8, int i9, boolean z8) {
            this.f14890i = i8;
            this.f14891j = i9;
            this.f14892k = z8;
            return this;
        }

        public a H(Context context, boolean z8) {
            Point pointO = m0.O(context);
            return G(pointO.x, pointO.y, z8);
        }
    }

    static {
        a0 a0VarA = new a().A();
        G = a0VarA;
        H = a0VarA;
        I = new i.a() { // from class: n2.z
            @Override // v0.i.a
            public final v0.i a(Bundle bundle) {
                return a0.a(bundle);
            }
        };
    }

    protected a0(a aVar) {
        this.f14862g = aVar.f14882a;
        this.f14863h = aVar.f14883b;
        this.f14864i = aVar.f14884c;
        this.f14865j = aVar.f14885d;
        this.f14866k = aVar.f14886e;
        this.f14867l = aVar.f14887f;
        this.f14868m = aVar.f14888g;
        this.f14869n = aVar.f14889h;
        this.f14870o = aVar.f14890i;
        this.f14871p = aVar.f14891j;
        this.f14872q = aVar.f14892k;
        this.f14873r = aVar.f14893l;
        this.f14874s = aVar.f14894m;
        this.f14875t = aVar.f14895n;
        this.f14876u = aVar.f14896o;
        this.f14877v = aVar.f14897p;
        this.f14878w = aVar.f14898q;
        this.f14879x = aVar.f14899r;
        this.f14880y = aVar.f14900s;
        this.f14881z = aVar.f14901t;
        this.A = aVar.f14902u;
        this.B = aVar.f14903v;
        this.C = aVar.f14904w;
        this.D = aVar.f14905x;
        this.E = com.google.common.collect.r.c(aVar.f14906y);
        this.F = com.google.common.collect.s.l(aVar.f14907z);
    }

    public static a0 a(Bundle bundle) {
        return new a(bundle).A();
    }

    protected static String b(int i8) {
        return Integer.toString(i8, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return this.f14862g == a0Var.f14862g && this.f14863h == a0Var.f14863h && this.f14864i == a0Var.f14864i && this.f14865j == a0Var.f14865j && this.f14866k == a0Var.f14866k && this.f14867l == a0Var.f14867l && this.f14868m == a0Var.f14868m && this.f14869n == a0Var.f14869n && this.f14872q == a0Var.f14872q && this.f14870o == a0Var.f14870o && this.f14871p == a0Var.f14871p && this.f14873r.equals(a0Var.f14873r) && this.f14874s == a0Var.f14874s && this.f14875t.equals(a0Var.f14875t) && this.f14876u == a0Var.f14876u && this.f14877v == a0Var.f14877v && this.f14878w == a0Var.f14878w && this.f14879x.equals(a0Var.f14879x) && this.f14880y.equals(a0Var.f14880y) && this.f14881z == a0Var.f14881z && this.A == a0Var.A && this.B == a0Var.B && this.C == a0Var.C && this.D == a0Var.D && this.E.equals(a0Var.E) && this.F.equals(a0Var.F);
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((this.f14862g + 31) * 31) + this.f14863h) * 31) + this.f14864i) * 31) + this.f14865j) * 31) + this.f14866k) * 31) + this.f14867l) * 31) + this.f14868m) * 31) + this.f14869n) * 31) + (this.f14872q ? 1 : 0)) * 31) + this.f14870o) * 31) + this.f14871p) * 31) + this.f14873r.hashCode()) * 31) + this.f14874s) * 31) + this.f14875t.hashCode()) * 31) + this.f14876u) * 31) + this.f14877v) * 31) + this.f14878w) * 31) + this.f14879x.hashCode()) * 31) + this.f14880y.hashCode()) * 31) + this.f14881z) * 31) + this.A) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + this.E.hashCode()) * 31) + this.F.hashCode();
    }
}
