package com.bumptech.glide.manager;

import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
class a implements Lifecycle {

    /* renamed from: a, reason: collision with root package name */
    private final Set<LifecycleListener> f4077a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private boolean f4078b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f4079c;

    a() {
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void a(LifecycleListener lifecycleListener) {
        this.f4077a.add(lifecycleListener);
        if (this.f4079c) {
            lifecycleListener.onDestroy();
        } else if (this.f4078b) {
            lifecycleListener.onStart();
        } else {
            lifecycleListener.Q();
        }
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void b(LifecycleListener lifecycleListener) {
        this.f4077a.remove(lifecycleListener);
    }

    void c() {
        this.f4079c = true;
        Iterator it = Util.j(this.f4077a).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).onDestroy();
        }
    }

    void d() {
        this.f4078b = true;
        Iterator it = Util.j(this.f4077a).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).onStart();
        }
    }

    void e() {
        this.f4078b = false;
        Iterator it = Util.j(this.f4077a).iterator();
        while (it.hasNext()) {
            ((LifecycleListener) it.next()).Q();
        }
    }
}
