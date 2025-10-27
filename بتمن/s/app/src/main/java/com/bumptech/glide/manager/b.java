package com.bumptech.glide.manager;

/* loaded from: classes.dex */
class b implements Lifecycle {
    b() {
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void a(LifecycleListener lifecycleListener) {
        lifecycleListener.onStart();
    }

    @Override // com.bumptech.glide.manager.Lifecycle
    public void b(LifecycleListener lifecycleListener) {
    }
}
