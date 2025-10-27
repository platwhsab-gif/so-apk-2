package androidx.activity.result;

import androidx.activity.result.c;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes.dex */
class ActivityResultRegistry$1 implements LifecycleEventObserver {

    /* renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f632g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ a f633h;

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ c.a f634i;

    /* renamed from: j, reason: collision with root package name */
    final /* synthetic */ c f635j;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (!Lifecycle.Event.ON_START.equals(event)) {
            if (Lifecycle.Event.ON_STOP.equals(event)) {
                this.f635j.f649f.remove(this.f632g);
                return;
            } else {
                if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                    this.f635j.k(this.f632g);
                    return;
                }
                return;
            }
        }
        this.f635j.f649f.put(this.f632g, new c.b<>(this.f633h, this.f634i));
        if (this.f635j.f650g.containsKey(this.f632g)) {
            Object obj = this.f635j.f650g.get(this.f632g);
            this.f635j.f650g.remove(this.f632g);
            this.f633h.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f635j.f651h.getParcelable(this.f632g);
        if (activityResult != null) {
            this.f635j.f651h.remove(this.f632g);
            this.f633h.a(this.f634i.c(activityResult.b(), activityResult.a()));
        }
    }
}
