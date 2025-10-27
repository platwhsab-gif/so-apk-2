package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback {
    private static final boolean D = Log.isLoggable("Request", 2);
    private int A;
    private boolean B;
    private RuntimeException C;

    /* renamed from: a, reason: collision with root package name */
    private final String f4141a;

    /* renamed from: b, reason: collision with root package name */
    private final StateVerifier f4142b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f4143c;

    /* renamed from: d, reason: collision with root package name */
    private final RequestListener<R> f4144d;

    /* renamed from: e, reason: collision with root package name */
    private final RequestCoordinator f4145e;

    /* renamed from: f, reason: collision with root package name */
    private final Context f4146f;

    /* renamed from: g, reason: collision with root package name */
    private final GlideContext f4147g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f4148h;

    /* renamed from: i, reason: collision with root package name */
    private final Class<R> f4149i;

    /* renamed from: j, reason: collision with root package name */
    private final BaseRequestOptions<?> f4150j;

    /* renamed from: k, reason: collision with root package name */
    private final int f4151k;

    /* renamed from: l, reason: collision with root package name */
    private final int f4152l;

    /* renamed from: m, reason: collision with root package name */
    private final Priority f4153m;

    /* renamed from: n, reason: collision with root package name */
    private final Target<R> f4154n;

    /* renamed from: o, reason: collision with root package name */
    private final List<RequestListener<R>> f4155o;

    /* renamed from: p, reason: collision with root package name */
    private final TransitionFactory<? super R> f4156p;

    /* renamed from: q, reason: collision with root package name */
    private final Executor f4157q;

    /* renamed from: r, reason: collision with root package name */
    private Resource<R> f4158r;

    /* renamed from: s, reason: collision with root package name */
    private Engine.LoadStatus f4159s;

    /* renamed from: t, reason: collision with root package name */
    private long f4160t;

    /* renamed from: u, reason: collision with root package name */
    private volatile Engine f4161u;

    /* renamed from: v, reason: collision with root package name */
    private a f4162v;

    /* renamed from: w, reason: collision with root package name */
    private Drawable f4163w;

    /* renamed from: x, reason: collision with root package name */
    private Drawable f4164x;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f4165y;

    /* renamed from: z, reason: collision with root package name */
    private int f4166z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private SingleRequest(Context context, GlideContext glideContext, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i8, int i9, Priority priority, Target<R> target, RequestListener<R> requestListener, List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        this.f4141a = D ? String.valueOf(super.hashCode()) : null;
        this.f4142b = StateVerifier.a();
        this.f4143c = obj;
        this.f4146f = context;
        this.f4147g = glideContext;
        this.f4148h = obj2;
        this.f4149i = cls;
        this.f4150j = baseRequestOptions;
        this.f4151k = i8;
        this.f4152l = i9;
        this.f4153m = priority;
        this.f4154n = target;
        this.f4144d = requestListener;
        this.f4155o = list;
        this.f4145e = requestCoordinator;
        this.f4161u = engine;
        this.f4156p = transitionFactory;
        this.f4157q = executor;
        this.f4162v = a.PENDING;
        if (this.C == null && glideContext.g().a(GlideBuilder.LogRequestOrigins.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    private void A() {
        if (l()) {
            Drawable drawableP = this.f4148h == null ? p() : null;
            if (drawableP == null) {
                drawableP = o();
            }
            if (drawableP == null) {
                drawableP = q();
            }
            this.f4154n.e(drawableP);
        }
    }

    private void i() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean k() {
        RequestCoordinator requestCoordinator = this.f4145e;
        return requestCoordinator == null || requestCoordinator.k(this);
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f4145e;
        return requestCoordinator == null || requestCoordinator.e(this);
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f4145e;
        return requestCoordinator == null || requestCoordinator.g(this);
    }

    private void n() {
        i();
        this.f4142b.c();
        this.f4154n.a(this);
        Engine.LoadStatus loadStatus = this.f4159s;
        if (loadStatus != null) {
            loadStatus.a();
            this.f4159s = null;
        }
    }

    private Drawable o() {
        if (this.f4163w == null) {
            Drawable drawableM = this.f4150j.m();
            this.f4163w = drawableM;
            if (drawableM == null && this.f4150j.k() > 0) {
                this.f4163w = s(this.f4150j.k());
            }
        }
        return this.f4163w;
    }

    private Drawable p() {
        if (this.f4165y == null) {
            Drawable drawableN = this.f4150j.n();
            this.f4165y = drawableN;
            if (drawableN == null && this.f4150j.p() > 0) {
                this.f4165y = s(this.f4150j.p());
            }
        }
        return this.f4165y;
    }

    private Drawable q() {
        if (this.f4164x == null) {
            Drawable drawableW = this.f4150j.w();
            this.f4164x = drawableW;
            if (drawableW == null && this.f4150j.x() > 0) {
                this.f4164x = s(this.f4150j.x());
            }
        }
        return this.f4164x;
    }

    private boolean r() {
        RequestCoordinator requestCoordinator = this.f4145e;
        return requestCoordinator == null || !requestCoordinator.c().b();
    }

    private Drawable s(int i8) {
        return DrawableDecoderCompat.a(this.f4147g, i8, this.f4150j.D() != null ? this.f4150j.D() : this.f4146f.getTheme());
    }

    private void t(String str) {
        Log.v("Request", str + " this: " + this.f4141a);
    }

    private static int u(int i8, float f8) {
        return i8 == Integer.MIN_VALUE ? i8 : Math.round(f8 * i8);
    }

    private void v() {
        RequestCoordinator requestCoordinator = this.f4145e;
        if (requestCoordinator != null) {
            requestCoordinator.a(this);
        }
    }

    private void w() {
        RequestCoordinator requestCoordinator = this.f4145e;
        if (requestCoordinator != null) {
            requestCoordinator.i(this);
        }
    }

    public static <R> SingleRequest<R> x(Context context, GlideContext glideContext, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i8, int i9, Priority priority, Target<R> target, RequestListener<R> requestListener, List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        return new SingleRequest<>(context, glideContext, obj, obj2, cls, baseRequestOptions, i8, i9, priority, target, requestListener, list, requestCoordinator, engine, transitionFactory, executor);
    }

    private void y(GlideException glideException, int i8) {
        boolean zD;
        this.f4142b.c();
        synchronized (this.f4143c) {
            glideException.k(this.C);
            int iH = this.f4147g.h();
            if (iH <= i8) {
                Log.w("Glide", "Load failed for " + this.f4148h + " with size [" + this.f4166z + "x" + this.A + "]", glideException);
                if (iH <= 4) {
                    glideException.g("Glide");
                }
            }
            this.f4159s = null;
            this.f4162v = a.FAILED;
            boolean z8 = true;
            this.B = true;
            try {
                List<RequestListener<R>> list = this.f4155o;
                if (list != null) {
                    Iterator<RequestListener<R>> it = list.iterator();
                    zD = false;
                    while (it.hasNext()) {
                        zD |= it.next().d(glideException, this.f4148h, this.f4154n, r());
                    }
                } else {
                    zD = false;
                }
                RequestListener<R> requestListener = this.f4144d;
                if (requestListener == null || !requestListener.d(glideException, this.f4148h, this.f4154n, r())) {
                    z8 = false;
                }
                if (!(zD | z8)) {
                    A();
                }
                this.B = false;
                v();
            } catch (Throwable th) {
                this.B = false;
                throw th;
            }
        }
    }

    private void z(Resource<R> resource, R r8, DataSource dataSource, boolean z8) {
        boolean zF;
        boolean zR = r();
        this.f4162v = a.COMPLETE;
        this.f4158r = resource;
        if (this.f4147g.h() <= 3) {
            Log.d("Glide", "Finished loading " + r8.getClass().getSimpleName() + " from " + dataSource + " for " + this.f4148h + " with size [" + this.f4166z + "x" + this.A + "] in " + LogTime.a(this.f4160t) + " ms");
        }
        boolean z9 = true;
        this.B = true;
        try {
            List<RequestListener<R>> list = this.f4155o;
            if (list != null) {
                Iterator<RequestListener<R>> it = list.iterator();
                zF = false;
                while (it.hasNext()) {
                    zF |= it.next().f(r8, this.f4148h, this.f4154n, dataSource, zR);
                }
            } else {
                zF = false;
            }
            RequestListener<R> requestListener = this.f4144d;
            if (requestListener == null || !requestListener.f(r8, this.f4148h, this.f4154n, dataSource, zR)) {
                z9 = false;
            }
            if (!(z9 | zF)) {
                this.f4154n.b(r8, this.f4156p.a(dataSource, zR));
            }
            this.B = false;
            w();
        } catch (Throwable th) {
            this.B = false;
            throw th;
        }
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public void a(GlideException glideException) {
        y(glideException, 5);
    }

    @Override // com.bumptech.glide.request.Request
    public boolean b() {
        boolean z8;
        synchronized (this.f4143c) {
            z8 = this.f4162v == a.COMPLETE;
        }
        return z8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.ResourceCallback
    public void c(Resource<?> resource, DataSource dataSource, boolean z8) {
        this.f4142b.c();
        Resource<?> resource2 = null;
        try {
            synchronized (this.f4143c) {
                try {
                    this.f4159s = null;
                    if (resource == null) {
                        a(new GlideException("Expected to receive a Resource<R> with an object of " + this.f4149i + " inside, but instead got null."));
                        return;
                    }
                    Object obj = resource.get();
                    try {
                        if (obj != null && this.f4149i.isAssignableFrom(obj.getClass())) {
                            if (m()) {
                                z(resource, obj, dataSource, z8);
                                return;
                            }
                            this.f4158r = null;
                            this.f4162v = a.COMPLETE;
                            this.f4161u.k(resource);
                            return;
                        }
                        this.f4158r = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f4149i);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(resource);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        a(new GlideException(sb.toString()));
                        this.f4161u.k(resource);
                    } catch (Throwable th) {
                        resource2 = resource;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (resource2 != null) {
                this.f4161u.k(resource2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f4143c) {
            i();
            this.f4142b.c();
            a aVar = this.f4162v;
            a aVar2 = a.CLEARED;
            if (aVar == aVar2) {
                return;
            }
            n();
            Resource<R> resource = this.f4158r;
            if (resource != null) {
                this.f4158r = null;
            } else {
                resource = null;
            }
            if (k()) {
                this.f4154n.j(q());
            }
            this.f4162v = aVar2;
            if (resource != null) {
                this.f4161u.k(resource);
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean d(Request request) {
        int i8;
        int i9;
        Object obj;
        Class<R> cls;
        BaseRequestOptions<?> baseRequestOptions;
        Priority priority;
        int size;
        int i10;
        int i11;
        Object obj2;
        Class<R> cls2;
        BaseRequestOptions<?> baseRequestOptions2;
        Priority priority2;
        int size2;
        if (!(request instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f4143c) {
            i8 = this.f4151k;
            i9 = this.f4152l;
            obj = this.f4148h;
            cls = this.f4149i;
            baseRequestOptions = this.f4150j;
            priority = this.f4153m;
            List<RequestListener<R>> list = this.f4155o;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) request;
        synchronized (singleRequest.f4143c) {
            i10 = singleRequest.f4151k;
            i11 = singleRequest.f4152l;
            obj2 = singleRequest.f4148h;
            cls2 = singleRequest.f4149i;
            baseRequestOptions2 = singleRequest.f4150j;
            priority2 = singleRequest.f4153m;
            List<RequestListener<R>> list2 = singleRequest.f4155o;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i8 == i10 && i9 == i11 && Util.c(obj, obj2) && cls.equals(cls2) && baseRequestOptions.equals(baseRequestOptions2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public void e(int i8, int i9) throws Throwable {
        Object obj;
        this.f4142b.c();
        Object obj2 = this.f4143c;
        synchronized (obj2) {
            try {
                try {
                    boolean z8 = D;
                    if (z8) {
                        t("Got onSizeReady in " + LogTime.a(this.f4160t));
                    }
                    if (this.f4162v == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        this.f4162v = aVar;
                        float fC = this.f4150j.C();
                        this.f4166z = u(i8, fC);
                        this.A = u(i9, fC);
                        if (z8) {
                            t("finished setup for calling load in " + LogTime.a(this.f4160t));
                        }
                        obj = obj2;
                        try {
                            this.f4159s = this.f4161u.f(this.f4147g, this.f4148h, this.f4150j.B(), this.f4166z, this.A, this.f4150j.A(), this.f4149i, this.f4153m, this.f4150j.j(), this.f4150j.E(), this.f4150j.P(), this.f4150j.K(), this.f4150j.s(), this.f4150j.I(), this.f4150j.G(), this.f4150j.F(), this.f4150j.q(), this, this.f4157q);
                            if (this.f4162v != aVar) {
                                this.f4159s = null;
                            }
                            if (z8) {
                                t("finished onSizeReady in " + LogTime.a(this.f4160t));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = obj2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean f() {
        boolean z8;
        synchronized (this.f4143c) {
            z8 = this.f4162v == a.CLEARED;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public Object g() {
        this.f4142b.c();
        return this.f4143c;
    }

    @Override // com.bumptech.glide.request.Request
    public void h() {
        synchronized (this.f4143c) {
            i();
            this.f4142b.c();
            this.f4160t = LogTime.b();
            if (this.f4148h == null) {
                if (Util.u(this.f4151k, this.f4152l)) {
                    this.f4166z = this.f4151k;
                    this.A = this.f4152l;
                }
                y(new GlideException("Received null model"), p() == null ? 5 : 3);
                return;
            }
            a aVar = this.f4162v;
            a aVar2 = a.RUNNING;
            if (aVar == aVar2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (aVar == a.COMPLETE) {
                c(this.f4158r, DataSource.MEMORY_CACHE, false);
                return;
            }
            a aVar3 = a.WAITING_FOR_SIZE;
            this.f4162v = aVar3;
            if (Util.u(this.f4151k, this.f4152l)) {
                e(this.f4151k, this.f4152l);
            } else {
                this.f4154n.k(this);
            }
            a aVar4 = this.f4162v;
            if ((aVar4 == aVar2 || aVar4 == aVar3) && l()) {
                this.f4154n.g(q());
            }
            if (D) {
                t("finished run method in " + LogTime.a(this.f4160t));
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z8;
        synchronized (this.f4143c) {
            a aVar = this.f4162v;
            z8 = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean j() {
        boolean z8;
        synchronized (this.f4143c) {
            z8 = this.f4162v == a.COMPLETE;
        }
        return z8;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.f4143c) {
            if (isRunning()) {
                clear();
            }
        }
    }
}
