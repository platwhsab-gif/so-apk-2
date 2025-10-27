package io.flutter.embedding.engine;

import a5.a;
import android.app.Activity;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import b5.c;
import i5.m;
import i5.n;
import i5.p;
import i5.q;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
class c implements a5.b, b5.b {

    /* renamed from: b, reason: collision with root package name */
    private final io.flutter.embedding.engine.a f12464b;

    /* renamed from: c, reason: collision with root package name */
    private final a.b f12465c;

    /* renamed from: e, reason: collision with root package name */
    private io.flutter.embedding.android.c<Activity> f12467e;

    /* renamed from: f, reason: collision with root package name */
    private C0136c f12468f;

    /* renamed from: i, reason: collision with root package name */
    private Service f12471i;

    /* renamed from: j, reason: collision with root package name */
    private f f12472j;

    /* renamed from: l, reason: collision with root package name */
    private BroadcastReceiver f12474l;

    /* renamed from: m, reason: collision with root package name */
    private d f12475m;

    /* renamed from: o, reason: collision with root package name */
    private ContentProvider f12477o;

    /* renamed from: p, reason: collision with root package name */
    private e f12478p;

    /* renamed from: a, reason: collision with root package name */
    private final Map<Class<? extends a5.a>, a5.a> f12463a = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map<Class<? extends a5.a>, b5.a> f12466d = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    private boolean f12469g = false;

    /* renamed from: h, reason: collision with root package name */
    private final Map<Class<? extends a5.a>, f5.a> f12470h = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    private final Map<Class<? extends a5.a>, c5.a> f12473k = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    private final Map<Class<? extends a5.a>, d5.a> f12476n = new HashMap();

    private static class b implements a.InterfaceC0007a {

        /* renamed from: a, reason: collision with root package name */
        final y4.d f12479a;

        private b(y4.d dVar) {
            this.f12479a = dVar;
        }

        @Override // a5.a.InterfaceC0007a
        public String a(String str) {
            return this.f12479a.h(str);
        }
    }

    /* renamed from: io.flutter.embedding.engine.c$c, reason: collision with other inner class name */
    private static class C0136c implements b5.c {

        /* renamed from: a, reason: collision with root package name */
        private final Activity f12480a;

        /* renamed from: b, reason: collision with root package name */
        private final HiddenLifecycleReference f12481b;

        /* renamed from: c, reason: collision with root package name */
        private final Set<p> f12482c = new HashSet();

        /* renamed from: d, reason: collision with root package name */
        private final Set<m> f12483d = new HashSet();

        /* renamed from: e, reason: collision with root package name */
        private final Set<n> f12484e = new HashSet();

        /* renamed from: f, reason: collision with root package name */
        private final Set<q> f12485f = new HashSet();

        /* renamed from: g, reason: collision with root package name */
        private final Set<c.a> f12486g = new HashSet();

        public C0136c(Activity activity, Lifecycle lifecycle) {
            this.f12480a = activity;
            this.f12481b = new HiddenLifecycleReference(lifecycle);
        }

        @Override // b5.c
        public void a(m mVar) {
            this.f12483d.add(mVar);
        }

        boolean b(int i8, int i9, Intent intent) {
            boolean z8;
            Iterator it = new HashSet(this.f12483d).iterator();
            while (true) {
                while (it.hasNext()) {
                    z8 = ((m) it.next()).w(i8, i9, intent) || z8;
                }
                return z8;
            }
        }

        void c(Intent intent) {
            Iterator<n> it = this.f12484e.iterator();
            while (it.hasNext()) {
                it.next().K(intent);
            }
        }

        boolean d(int i8, String[] strArr, int[] iArr) {
            boolean z8;
            Iterator<p> it = this.f12482c.iterator();
            while (true) {
                while (it.hasNext()) {
                    z8 = it.next().onRequestPermissionsResult(i8, strArr, iArr) || z8;
                }
                return z8;
            }
        }

        @Override // b5.c
        public Activity e() {
            return this.f12480a;
        }

        @Override // b5.c
        public void f(p pVar) {
            this.f12482c.add(pVar);
        }

        @Override // b5.c
        public void g(p pVar) {
            this.f12482c.remove(pVar);
        }

        @Override // b5.c
        public Object getLifecycle() {
            return this.f12481b;
        }

        @Override // b5.c
        public void h(n nVar) {
            this.f12484e.add(nVar);
        }

        @Override // b5.c
        public void i(m mVar) {
            this.f12483d.remove(mVar);
        }

        @Override // b5.c
        public void j(n nVar) {
            this.f12484e.remove(nVar);
        }

        void k(Bundle bundle) {
            Iterator<c.a> it = this.f12486g.iterator();
            while (it.hasNext()) {
                it.next().I(bundle);
            }
        }

        void l(Bundle bundle) {
            Iterator<c.a> it = this.f12486g.iterator();
            while (it.hasNext()) {
                it.next().H(bundle);
            }
        }

        void m() {
            Iterator<q> it = this.f12485f.iterator();
            while (it.hasNext()) {
                it.next().J();
            }
        }
    }

    private static class d implements c5.b {
    }

    private static class e implements d5.b {
    }

    private static class f implements f5.b {
    }

    c(Context context, io.flutter.embedding.engine.a aVar, y4.d dVar) {
        this.f12464b = aVar;
        this.f12465c = new a.b(context, aVar, aVar.i(), aVar.r(), aVar.p().H(), new b(dVar));
    }

    private void b(Activity activity, Lifecycle lifecycle) {
        this.f12468f = new C0136c(activity, lifecycle);
        this.f12464b.p().Y(activity.getIntent().getBooleanExtra("enable-software-rendering", false));
        this.f12464b.p().u(activity, this.f12464b.r(), this.f12464b.i());
        for (b5.a aVar : this.f12466d.values()) {
            if (this.f12469g) {
                aVar.f(this.f12468f);
            } else {
                aVar.d(this.f12468f);
            }
        }
        this.f12469g = false;
    }

    private void d() {
        this.f12464b.p().B();
        this.f12467e = null;
        this.f12468f = null;
    }

    private void e() throws RuntimeException {
        if (j()) {
            M();
            return;
        }
        if (m()) {
            h();
        } else if (k()) {
            f();
        } else if (l()) {
            g();
        }
    }

    private boolean j() {
        return this.f12467e != null;
    }

    private boolean k() {
        return this.f12474l != null;
    }

    private boolean l() {
        return this.f12477o != null;
    }

    private boolean m() {
        return this.f12471i != null;
    }

    @Override // b5.b
    public void H(Bundle bundle) throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#onSaveInstanceState");
        try {
            this.f12468f.l(bundle);
        } finally {
            u5.d.b();
        }
    }

    @Override // b5.b
    public void I(Bundle bundle) throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#onRestoreInstanceState");
        try {
            this.f12468f.k(bundle);
        } finally {
            u5.d.b();
        }
    }

    @Override // b5.b
    public void J() throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#onUserLeaveHint");
        try {
            this.f12468f.m();
        } finally {
            u5.d.b();
        }
    }

    @Override // b5.b
    public void K(Intent intent) throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#onNewIntent");
        try {
            this.f12468f.c(intent);
        } finally {
            u5.d.b();
        }
    }

    @Override // b5.b
    public void L(io.flutter.embedding.android.c<Activity> cVar, Lifecycle lifecycle) throws RuntimeException {
        u5.d.a("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            io.flutter.embedding.android.c<Activity> cVar2 = this.f12467e;
            if (cVar2 != null) {
                cVar2.c();
            }
            e();
            this.f12467e = cVar;
            b(cVar.d(), lifecycle);
        } finally {
            u5.d.b();
        }
    }

    @Override // b5.b
    public void M() throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#detachFromActivity");
        try {
            Iterator<b5.a> it = this.f12466d.values().iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            d();
        } finally {
            u5.d.b();
        }
    }

    @Override // b5.b
    public void N() throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
        try {
            this.f12469g = true;
            Iterator<b5.a> it = this.f12466d.values().iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            d();
        } finally {
            u5.d.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // a5.b
    public void a(a5.a aVar) throws RuntimeException {
        u5.d.a("FlutterEngineConnectionRegistry#add " + aVar.getClass().getSimpleName());
        try {
            if (i(aVar.getClass())) {
                u4.b.f("FlutterEngineCxnRegstry", "Attempted to register plugin (" + aVar + ") but it was already registered with this FlutterEngine (" + this.f12464b + ").");
                return;
            }
            u4.b.e("FlutterEngineCxnRegstry", "Adding plugin: " + aVar);
            this.f12463a.put(aVar.getClass(), aVar);
            aVar.c(this.f12465c);
            if (aVar instanceof b5.a) {
                b5.a aVar2 = (b5.a) aVar;
                this.f12466d.put(aVar.getClass(), aVar2);
                if (j()) {
                    aVar2.d(this.f12468f);
                }
            }
            if (aVar instanceof f5.a) {
                f5.a aVar3 = (f5.a) aVar;
                this.f12470h.put(aVar.getClass(), aVar3);
                if (m()) {
                    aVar3.a(this.f12472j);
                }
            }
            if (aVar instanceof c5.a) {
                c5.a aVar4 = (c5.a) aVar;
                this.f12473k.put(aVar.getClass(), aVar4);
                if (k()) {
                    aVar4.a(this.f12475m);
                }
            }
            if (aVar instanceof d5.a) {
                d5.a aVar5 = (d5.a) aVar;
                this.f12476n.put(aVar.getClass(), aVar5);
                if (l()) {
                    aVar5.a(this.f12478p);
                }
            }
        } finally {
            u5.d.b();
        }
    }

    public void c() {
        u4.b.e("FlutterEngineCxnRegstry", "Destroying.");
        e();
        p();
    }

    public void f() throws RuntimeException {
        if (!k()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from a BroadcastReceiver when no BroadcastReceiver was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#detachFromBroadcastReceiver");
        try {
            Iterator<c5.a> it = this.f12473k.values().iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        } finally {
            u5.d.b();
        }
    }

    public void g() throws RuntimeException {
        if (!l()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from a ContentProvider when no ContentProvider was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#detachFromContentProvider");
        try {
            Iterator<d5.a> it = this.f12476n.values().iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        } finally {
            u5.d.b();
        }
    }

    public void h() throws RuntimeException {
        if (!m()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to detach plugins from a Service when no Service was attached.");
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#detachFromService");
        try {
            Iterator<f5.a> it = this.f12470h.values().iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f12471i = null;
        } finally {
            u5.d.b();
        }
    }

    public boolean i(Class<? extends a5.a> cls) {
        return this.f12463a.containsKey(cls);
    }

    public void n(Class<? extends a5.a> cls) throws RuntimeException {
        a5.a aVar = this.f12463a.get(cls);
        if (aVar == null) {
            return;
        }
        u5.d.a("FlutterEngineConnectionRegistry#remove " + cls.getSimpleName());
        try {
            if (aVar instanceof b5.a) {
                if (j()) {
                    ((b5.a) aVar).b();
                }
                this.f12466d.remove(cls);
            }
            if (aVar instanceof f5.a) {
                if (m()) {
                    ((f5.a) aVar).b();
                }
                this.f12470h.remove(cls);
            }
            if (aVar instanceof c5.a) {
                if (k()) {
                    ((c5.a) aVar).b();
                }
                this.f12473k.remove(cls);
            }
            if (aVar instanceof d5.a) {
                if (l()) {
                    ((d5.a) aVar).b();
                }
                this.f12476n.remove(cls);
            }
            aVar.j(this.f12465c);
            this.f12463a.remove(cls);
        } finally {
            u5.d.b();
        }
    }

    public void o(Set<Class<? extends a5.a>> set) throws RuntimeException {
        Iterator<Class<? extends a5.a>> it = set.iterator();
        while (it.hasNext()) {
            n(it.next());
        }
    }

    @Override // b5.b
    public boolean onRequestPermissionsResult(int i8, String[] strArr, int[] iArr) throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
            return false;
        }
        u5.d.a("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
        try {
            return this.f12468f.d(i8, strArr, iArr);
        } finally {
            u5.d.b();
        }
    }

    public void p() throws RuntimeException {
        o(new HashSet(this.f12463a.keySet()));
        this.f12463a.clear();
    }

    @Override // b5.b
    public boolean w(int i8, int i9, Intent intent) throws RuntimeException {
        if (!j()) {
            u4.b.b("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
            return false;
        }
        u5.d.a("FlutterEngineConnectionRegistry#onActivityResult");
        try {
            return this.f12468f.b(i8, i9, intent);
        } finally {
            u5.d.b();
        }
    }
}
