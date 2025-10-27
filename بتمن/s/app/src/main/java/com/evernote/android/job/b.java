package com.evernote.android.job;

import android.content.Context;
import android.os.Bundle;
import com.evernote.android.job.l;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: i, reason: collision with root package name */
    private static final o0.d f4290i = new o0.d("Job");

    /* renamed from: a, reason: collision with root package name */
    private C0068b f4291a;

    /* renamed from: b, reason: collision with root package name */
    private WeakReference<Context> f4292b;

    /* renamed from: c, reason: collision with root package name */
    private Context f4293c;

    /* renamed from: d, reason: collision with root package name */
    private volatile boolean f4294d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f4295e;

    /* renamed from: f, reason: collision with root package name */
    private volatile long f4296f = -1;

    /* renamed from: g, reason: collision with root package name */
    private c f4297g = c.FAILURE;

    /* renamed from: h, reason: collision with root package name */
    private final Object f4298h = new Object();

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4299a;

        static {
            int[] iArr = new int[l.f.values().length];
            f4299a = iArr;
            try {
                iArr[l.f.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4299a[l.f.NOT_ROAMING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4299a[l.f.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4299a[l.f.METERED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: com.evernote.android.job.b$b, reason: collision with other inner class name */
    public static final class C0068b {

        /* renamed from: a, reason: collision with root package name */
        private final l f4300a;

        /* renamed from: b, reason: collision with root package name */
        private Bundle f4301b;

        private C0068b(l lVar, Bundle bundle) {
            this.f4300a = lVar;
            this.f4301b = bundle;
        }

        /* synthetic */ C0068b(l lVar, Bundle bundle, a aVar) {
            this(lVar, bundle);
        }

        public int a() {
            return this.f4300a.m();
        }

        l b() {
            return this.f4300a;
        }

        public String c() {
            return this.f4300a.r();
        }

        public boolean d() {
            return this.f4300a.w();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C0068b.class != obj.getClass()) {
                return false;
            }
            return this.f4300a.equals(((C0068b) obj).f4300a);
        }

        public int hashCode() {
            return this.f4300a.hashCode();
        }
    }

    public enum c {
        SUCCESS,
        FAILURE,
        RESCHEDULE
    }

    public final void a() {
        b(false);
    }

    final boolean b(boolean z8) {
        synchronized (this.f4298h) {
            if (h()) {
                return false;
            }
            if (!this.f4294d) {
                this.f4294d = true;
                o();
            }
            this.f4295e = z8 | this.f4295e;
            return true;
        }
    }

    protected final Context c() {
        Context context = this.f4292b.get();
        return context == null ? this.f4293c : context;
    }

    final long d() {
        long j8;
        synchronized (this.f4298h) {
            j8 = this.f4296f;
        }
        return j8;
    }

    protected final C0068b e() {
        return this.f4291a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f4291a.equals(((b) obj).f4291a);
    }

    final c f() {
        return this.f4297g;
    }

    final boolean g() {
        boolean z8;
        synchronized (this.f4298h) {
            z8 = this.f4295e;
        }
        return z8;
    }

    public final boolean h() {
        boolean z8;
        synchronized (this.f4298h) {
            z8 = this.f4296f > 0;
        }
        return z8;
    }

    public int hashCode() {
        return this.f4291a.hashCode();
    }

    protected boolean i() {
        return (e().b().C() && o0.c.a(c()).a()) ? false : true;
    }

    protected boolean j() {
        return !e().b().D() || o0.c.a(c()).b();
    }

    protected boolean k() {
        return !e().b().E() || o0.c.c(c());
    }

    protected boolean l() {
        l.f fVarA = e().b().A();
        l.f fVar = l.f.ANY;
        if (fVarA == fVar) {
            return true;
        }
        l.f fVarB = o0.c.b(c());
        int i8 = a.f4299a[fVarA.ordinal()];
        if (i8 == 1) {
            return fVarB != fVar;
        }
        if (i8 == 2) {
            return fVarB == l.f.NOT_ROAMING || fVarB == l.f.UNMETERED || fVarB == l.f.METERED;
        }
        if (i8 == 3) {
            return fVarB == l.f.UNMETERED;
        }
        if (i8 == 4) {
            return fVarB == l.f.CONNECTED || fVarB == l.f.NOT_ROAMING;
        }
        throw new IllegalStateException("not implemented");
    }

    protected boolean m() {
        return (e().b().F() && o0.c.d()) ? false : true;
    }

    boolean n(boolean z8) {
        if (z8 && !e().b().B()) {
            return true;
        }
        if (!j()) {
            f4290i.k("Job requires charging, reschedule");
            return false;
        }
        if (!k()) {
            f4290i.k("Job requires device to be idle, reschedule");
            return false;
        }
        if (!l()) {
            f4290i.l("Job requires network to be %s, but was %s", e().b().A(), o0.c.b(c()));
            return false;
        }
        if (!i()) {
            f4290i.k("Job requires battery not be low, reschedule");
            return false;
        }
        if (m()) {
            return true;
        }
        f4290i.k("Job requires storage not be low, reschedule");
        return false;
    }

    protected void o() {
    }

    protected void p(int i8) {
    }

    protected abstract c q(C0068b c0068b);

    final c r() {
        try {
            this.f4297g = n(true) ? q(e()) : e().d() ? c.FAILURE : c.RESCHEDULE;
            c cVar = this.f4297g;
            this.f4296f = System.currentTimeMillis();
            return cVar;
        } catch (Throwable th) {
            this.f4296f = System.currentTimeMillis();
            throw th;
        }
    }

    final b s(Context context) {
        this.f4292b = new WeakReference<>(context);
        this.f4293c = context.getApplicationContext();
        return this;
    }

    final b t(l lVar, Bundle bundle) {
        this.f4291a = new C0068b(lVar, bundle, null);
        return this;
    }

    public String toString() {
        return "job{id=" + this.f4291a.a() + ", finished=" + h() + ", result=" + this.f4297g + ", canceled=" + this.f4294d + ", periodic=" + this.f4291a.d() + ", class=" + getClass().getSimpleName() + ", tag=" + this.f4291a.c() + '}';
    }
}
