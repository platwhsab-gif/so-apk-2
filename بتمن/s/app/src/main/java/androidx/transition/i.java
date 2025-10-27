package androidx.transition;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private ViewGroup f2719a;

    /* renamed from: b, reason: collision with root package name */
    private Runnable f2720b;

    public static i b(ViewGroup viewGroup) {
        return (i) viewGroup.getTag(R.id.transition_current_scene);
    }

    static void c(ViewGroup viewGroup, i iVar) {
        viewGroup.setTag(R.id.transition_current_scene, iVar);
    }

    public void a() {
        Runnable runnable;
        if (b(this.f2719a) != this || (runnable = this.f2720b) == null) {
            return;
        }
        runnable.run();
    }
}
