package com.bumptech.glide.manager;

import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class TargetTracker implements LifecycleListener {

    /* renamed from: g, reason: collision with root package name */
    private final Set<Target<?>> f4076g = Collections.newSetFromMap(new WeakHashMap());

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void Q() {
        Iterator it = Util.j(this.f4076g).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).Q();
        }
    }

    public void d() {
        this.f4076g.clear();
    }

    public List<Target<?>> f() {
        return Util.j(this.f4076g);
    }

    public void h(Target<?> target) {
        this.f4076g.add(target);
    }

    public void l(Target<?> target) {
        this.f4076g.remove(target);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onDestroy() {
        Iterator it = Util.j(this.f4076g).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public void onStart() {
        Iterator it = Util.j(this.f4076g).iterator();
        while (it.hasNext()) {
            ((Target) it.next()).onStart();
        }
    }
}
