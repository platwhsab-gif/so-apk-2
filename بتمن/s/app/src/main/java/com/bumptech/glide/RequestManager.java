package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.manager.RequestTracker;
import com.bumptech.glide.manager.TargetTracker;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class RequestManager implements ComponentCallbacks2, LifecycleListener {

    /* renamed from: r, reason: collision with root package name */
    private static final RequestOptions f3252r = RequestOptions.o0(Bitmap.class).S();

    /* renamed from: s, reason: collision with root package name */
    private static final RequestOptions f3253s = RequestOptions.o0(GifDrawable.class).S();

    /* renamed from: t, reason: collision with root package name */
    private static final RequestOptions f3254t = RequestOptions.p0(DiskCacheStrategy.f3435c).b0(Priority.LOW).i0(true);

    /* renamed from: g, reason: collision with root package name */
    protected final Glide f3255g;

    /* renamed from: h, reason: collision with root package name */
    protected final Context f3256h;

    /* renamed from: i, reason: collision with root package name */
    final Lifecycle f3257i;

    /* renamed from: j, reason: collision with root package name */
    private final RequestTracker f3258j;

    /* renamed from: k, reason: collision with root package name */
    private final RequestManagerTreeNode f3259k;

    /* renamed from: l, reason: collision with root package name */
    private final TargetTracker f3260l;

    /* renamed from: m, reason: collision with root package name */
    private final Runnable f3261m;

    /* renamed from: n, reason: collision with root package name */
    private final ConnectivityMonitor f3262n;

    /* renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList<RequestListener<Object>> f3263o;

    /* renamed from: p, reason: collision with root package name */
    private RequestOptions f3264p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3265q;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestManager requestManager = RequestManager.this;
            requestManager.f3257i.a(requestManager);
        }
    }

    private class b implements ConnectivityMonitor.ConnectivityListener {

        /* renamed from: a, reason: collision with root package name */
        private final RequestTracker f3267a;

        b(RequestTracker requestTracker) {
            this.f3267a = requestTracker;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener
        public void a(boolean z8) {
            if (z8) {
                synchronized (RequestManager.this) {
                    this.f3267a.e();
                }
            }
        }
    }

    public RequestManager(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
        this(glide, lifecycle, requestManagerTreeNode, new RequestTracker(), glide.g(), context);
    }

    RequestManager(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, RequestTracker requestTracker, ConnectivityMonitorFactory connectivityMonitorFactory, Context context) {
        this.f3260l = new TargetTracker();
        a aVar = new a();
        this.f3261m = aVar;
        this.f3255g = glide;
        this.f3257i = lifecycle;
        this.f3259k = requestManagerTreeNode;
        this.f3258j = requestTracker;
        this.f3256h = context;
        ConnectivityMonitor connectivityMonitorA = connectivityMonitorFactory.a(context.getApplicationContext(), new b(requestTracker));
        this.f3262n = connectivityMonitorA;
        if (Util.r()) {
            Util.v(aVar);
        } else {
            lifecycle.a(this);
        }
        lifecycle.a(connectivityMonitorA);
        this.f3263o = new CopyOnWriteArrayList<>(glide.i().c());
        u(glide.i().d());
        glide.o(this);
    }

    private void x(Target<?> target) {
        boolean zW = w(target);
        Request requestI = target.i();
        if (zW || this.f3255g.p(target) || requestI == null) {
            return;
        }
        target.c(null);
        requestI.clear();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void Q() {
        s();
        this.f3260l.Q();
    }

    public <ResourceType> RequestBuilder<ResourceType> d(Class<ResourceType> cls) {
        return new RequestBuilder<>(this.f3255g, this, cls, this.f3256h);
    }

    public RequestBuilder<Bitmap> f() {
        return d(Bitmap.class).c(f3252r);
    }

    public RequestBuilder<Drawable> h() {
        return d(Drawable.class);
    }

    public void l(Target<?> target) {
        if (target == null) {
            return;
        }
        x(target);
    }

    List<RequestListener<Object>> m() {
        return this.f3263o;
    }

    synchronized RequestOptions n() {
        return this.f3264p;
    }

    <T> TransitionOptions<?, T> o(Class<T> cls) {
        return this.f3255g.i().e(cls);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onDestroy() {
        this.f3260l.onDestroy();
        Iterator<Target<?>> it = this.f3260l.f().iterator();
        while (it.hasNext()) {
            l(it.next());
        }
        this.f3260l.d();
        this.f3258j.b();
        this.f3257i.b(this);
        this.f3257i.b(this.f3262n);
        Util.w(this.f3261m);
        this.f3255g.s(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onStart() {
        t();
        this.f3260l.onStart();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i8) {
        if (i8 == 60 && this.f3265q) {
            r();
        }
    }

    public RequestBuilder<Drawable> p(String str) {
        return h().C0(str);
    }

    public synchronized void q() {
        this.f3258j.c();
    }

    public synchronized void r() {
        q();
        Iterator<RequestManager> it = this.f3259k.a().iterator();
        while (it.hasNext()) {
            it.next().q();
        }
    }

    public synchronized void s() {
        this.f3258j.d();
    }

    public synchronized void t() {
        this.f3258j.f();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f3258j + ", treeNode=" + this.f3259k + "}";
    }

    protected synchronized void u(RequestOptions requestOptions) {
        this.f3264p = requestOptions.f().d();
    }

    synchronized void v(Target<?> target, Request request) {
        this.f3260l.h(target);
        this.f3258j.g(request);
    }

    synchronized boolean w(Target<?> target) {
        Request requestI = target.i();
        if (requestI == null) {
            return true;
        }
        if (!this.f3258j.a(requestI)) {
            return false;
        }
        this.f3260l.l(target);
        target.c(null);
        return true;
    }
}
