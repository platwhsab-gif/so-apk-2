package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    private final i f2216a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f2217b;

    /* renamed from: d, reason: collision with root package name */
    int f2219d;

    /* renamed from: e, reason: collision with root package name */
    int f2220e;

    /* renamed from: f, reason: collision with root package name */
    int f2221f;

    /* renamed from: g, reason: collision with root package name */
    int f2222g;

    /* renamed from: h, reason: collision with root package name */
    int f2223h;

    /* renamed from: i, reason: collision with root package name */
    boolean f2224i;

    /* renamed from: k, reason: collision with root package name */
    String f2226k;

    /* renamed from: l, reason: collision with root package name */
    int f2227l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f2228m;

    /* renamed from: n, reason: collision with root package name */
    int f2229n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f2230o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList<String> f2231p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList<String> f2232q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList<Runnable> f2234s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList<a> f2218c = new ArrayList<>();

    /* renamed from: j, reason: collision with root package name */
    boolean f2225j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f2233r = false;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f2235a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f2236b;

        /* renamed from: c, reason: collision with root package name */
        int f2237c;

        /* renamed from: d, reason: collision with root package name */
        int f2238d;

        /* renamed from: e, reason: collision with root package name */
        int f2239e;

        /* renamed from: f, reason: collision with root package name */
        int f2240f;

        /* renamed from: g, reason: collision with root package name */
        Lifecycle.State f2241g;

        /* renamed from: h, reason: collision with root package name */
        Lifecycle.State f2242h;

        a() {
        }

        a(int i8, Fragment fragment) {
            this.f2235a = i8;
            this.f2236b = fragment;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.f2241g = state;
            this.f2242h = state;
        }
    }

    s(i iVar, ClassLoader classLoader) {
        this.f2216a = iVar;
        this.f2217b = classLoader;
    }

    public s b(int i8, Fragment fragment, String str) {
        j(i8, fragment, str, 1);
        return this;
    }

    s c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.M = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public s d(Fragment fragment, String str) {
        j(0, fragment, str, 1);
        return this;
    }

    void e(a aVar) {
        this.f2218c.add(aVar);
        aVar.f2237c = this.f2219d;
        aVar.f2238d = this.f2220e;
        aVar.f2239e = this.f2221f;
        aVar.f2240f = this.f2222g;
    }

    public abstract int f();

    public abstract int g();

    public abstract void h();

    public s i() {
        if (this.f2224i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f2225j = false;
        return this;
    }

    void j(int i8, Fragment fragment, String str, int i9) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.E;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.E + " now " + str);
            }
            fragment.E = str;
        }
        if (i8 != 0) {
            if (i8 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i10 = fragment.C;
            if (i10 != 0 && i10 != i8) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.C + " now " + i8);
            }
            fragment.C = i8;
            fragment.D = i8;
        }
        e(new a(i9, fragment));
    }

    public s k(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public s l(boolean z8) {
        this.f2233r = z8;
        return this;
    }
}
